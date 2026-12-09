'use client'

import Link from 'next/link'
import { useRouter } from 'next/navigation'
import { useCallback, useEffect, useRef, useState } from 'react'
import { ChevronLeftIcon, MusicIcon } from '@/components/icons'
import {
  answerBattle, battleLifeline, getBattle, leaveBattle, sendBattleEmote, setBattleReady,
  type BattleEmote, type BattleMatch, type BattleMove,
} from '@/lib/api/battle'
import { backgroundFor, MODE_LABEL, phaseOf, revealLine, type Pose } from '@/lib/battle/rules'
import { moveSound, play, playMusic, setSoundOn, soundOn, stopMusic } from '@/lib/battle/sound'
import { SideHud } from './BattleHud'
import Fighter from './Fighter'
import MoveFx from './MoveFx'
import QuestionCard from './QuestionCard'
import ResultPanel from './ResultPanel'
import RoomPanel from './RoomPanel'

interface Hit { move: BattleMove | null; damage: number; heal: number; beat: number }

const EMOTE_KEYS = [
  { key: 'hay_qua', text: 'Hay quá!' }, { key: 'oi', text: 'Ối!' }, { key: 'co_len', text: 'Cố lên!' },
  { key: 'choi_lai', text: 'Chơi lại nhé!' }, { key: 'cam_on', text: 'Cảm ơn!' },
]

/** The full-screen match: top bar, stage with the two fighters and effects, the question card, the result. */
export default function MatchScreen({ token, matchId, coinName }: { token: string; matchId: number; coinName: string }) {
  const router = useRouter()
  const [m, setM] = useState<BattleMatch | null>(null)
  const [error, setError] = useState('')
  const [now, setNow] = useState(() => Date.now())
  const [picked, setPicked] = useState<number | null>(null)
  const [hitOnOpp, setHitOnOpp] = useState<Hit>({ move: null, damage: 0, heal: 0, beat: 0 })
  const [hitOnMe, setHitOnMe] = useState<Hit>({ move: null, damage: 0, heal: 0, beat: 0 })
  const [poses, setPoses] = useState<{ me: Pose; opp: Pose; beat: number }>({ me: 'idle', opp: 'idle', beat: 0 })
  const [emotes, setEmotes] = useState<BattleEmote[]>([])
  const [sound, setSound] = useState(true)
  const [confirmLeave, setConfirmLeave] = useState(false)
  const offset = useRef(0)
  const lastSeen = useRef(0)
  const emoteSince = useRef(0)
  const away = useRef(false)
  const counted = useRef<number | null>(null)

  const take = useCallback((next: BattleMatch) => {
    offset.current = next.serverNow - Date.now()
    setM(next)
    if (next.emotes?.length) {
      emoteSince.current = Math.max(emoteSince.current, ...next.emotes.map(e => e.id))
      setEmotes(prev => [...prev, ...next.emotes!.filter(e => !prev.some(p => p.id === e.id))].slice(-4))
    }
  }, [])

  const load = useCallback(async () => {
    const { data, error: err } = await getBattle(token, matchId, emoteSince.current || undefined)
    if (err || !data) return setError(err ?? 'Không tải được trận đấu')
    setError('')
    take(data)
  }, [token, matchId, take])

  useEffect(() => {
    // eslint-disable-next-line react-hooks/set-state-in-effect
    setSound(soundOn())
    load()
  }, [load])

  // server clock, 10 frames a second for the timer
  useEffect(() => {
    const id = setInterval(() => setNow(Date.now() + offset.current), 100)
    return () => clearInterval(id)
  }, [])

  // polling: every second while the match runs, every 2 s in a room
  const status = m?.status
  useEffect(() => {
    if (status !== 'live' && status !== 'waiting') return
    const id = setInterval(load, status === 'live' ? 1000 : 2000)
    return () => clearInterval(id)
  }, [status, load])

  // a question that just opened or just closed: ask at once instead of waiting for the next tick
  const edge = m?.turn ? (now < m.turn.opensAt ? m.turn.opensAt : m.turn.expiresAt) : m?.nextOpensAt ?? m?.startsAt ?? null
  useEffect(() => {
    if (!edge || status !== 'live') return
    const wait = edge - (Date.now() + offset.current) + 120
    if (wait < 0 || wait > 30000) return
    const id = setTimeout(load, wait)
    return () => clearTimeout(id)
  }, [edge, status, load])

  // leaving the page during a question is noted (the server flags it, like Leo rank)
  useEffect(() => {
    const onHide = () => { if (document.hidden) away.current = true }
    document.addEventListener('visibilitychange', onHide)
    return () => document.removeEventListener('visibilitychange', onHide)
  }, [])

  // a new closed question: play the hits
  useEffect(() => {
    const last = m?.last
    if (!last || last.qNo === lastSeen.current) return
    const first = lastSeen.current === 0 && m?.status === 'ended'
    lastSeen.current = last.qNo
    if (first) return
    const beat = Date.now()
    /* eslint-disable react-hooks/set-state-in-effect */
    setPicked(null)
    away.current = false
    if (last.me.damage > 0 || last.me.move) setHitOnOpp({ move: last.me.move, damage: last.me.damage, heal: last.heal, beat })
    else if (last.heal > 0) setHitOnOpp({ move: null, damage: 0, heal: last.heal, beat })
    if (last.opp.damage > 0) setHitOnMe({ move: last.opp.move, damage: last.opp.damage, heal: 0, beat: beat + 1 })
    setPoses({
      me: last.me.correct ? (last.me.move && last.me.move !== 'thuong' && last.me.move !== 'kep' ? 'special' : 'attack') : last.opp.damage > 0 ? 'hurt' : 'idle',
      opp: last.opp.damage > 0 ? 'attack' : last.me.damage > 0 ? 'hurt' : 'idle',
      beat,
    })
    /* eslint-enable react-hooks/set-state-in-effect */
    if (last.me.correct) { play('sfx/right'); moveSound(last.me.move) } else play('sfx/wrong')
    if (last.opp.damage > 0) setTimeout(() => moveSound(last.opp.move ?? 'thuong'), 350)
    const back = setTimeout(() => setPoses(p => (p.beat === beat ? { ...p, me: 'idle', opp: 'idle' } : p)), 900)
    return () => clearTimeout(back)
  }, [m?.last, m?.status])

  // music and the end of the match
  useEffect(() => {
    if (!m) return
    if (m.status === 'live') playMusic(m.stage?.kind === 'boss' ? 'music/m_boss' : 'music/m_battle')
    if (m.status === 'ended' && counted.current !== m.id) {
      counted.current = m.id
      stopMusic()
      const out = m.result?.outcome
      if (m.result?.ko) play('voice/v_ko', 1)
      if (out === 'win') { play('sfx/win'); setTimeout(() => play('voice/v_win', 1), 900) } else if (out === 'lose') { play('sfx/lose'); setTimeout(() => play('voice/v_lose', 1), 900) }
    }
  }, [m])
  useEffect(() => () => stopMusic(), [])

  const readyId = useRef<number | null>(null)
  useEffect(() => {
    if (m?.status === 'live' && !m.last && readyId.current !== m.id) {
      readyId.current = m.id
      play('voice/v_ready', 1)
    }
  }, [m?.status, m?.last, m?.id])

  if (!m) {
    return (
      <div className="fixed inset-0 z-[90] flex items-center justify-center bg-battle-sky text-white">
        {error ? <p className="px-6 text-center">{error} · <Link href="/fun/battle" className="underline">Về sảnh</Link></p> : <p>Đang vào trận…</p>}
      </div>
    )
  }

  const phase = phaseOf(m, now)
  const bg = backgroundFor(m)
  const ended = phase === 'ended'
  const won = m.result?.outcome === 'win'
  const mePose: Pose = ended ? (won ? 'win' : m.me.hp <= 0 ? 'ko' : 'idle') : poses.me
  const oppPose: Pose = ended ? (!won && m.result?.outcome === 'lose' ? 'win' : m.opp.hp <= 0 ? 'ko' : 'idle') : poses.opp
  const twoHumans = m.mode === 'live' || m.mode === 'friend'

  const pick = async (option: number) => {
    if (!m.turn || picked != null) return
    setPicked(option)
    play('sfx/tap')
    const { data, error: err } = await answerBattle(token, m.id, m.turn.qNo, option, away.current)
    if (err || !data) { setError(err ?? 'Không gửi được câu trả lời'); return }
    take(data)
  }

  const lifeline = async (item: 'fifty' | 'time') => {
    const { data, error: err } = await battleLifeline(token, m.id, item)
    if (err || !data) return setError(err ?? 'Không dùng được vật phẩm')
    setError('')
    take(data)
  }

  const emote = async (key: string) => {
    const { data, error: err } = await sendBattleEmote(token, m.id, key)
    if (err || !data) return setError(err ?? '')
    play('sfx/emote')
    take(data)
  }

  const leave = async () => {
    const { data } = await leaveBattle(token, m.id)
    setConfirmLeave(false)
    // leaving a waiting room answers {left: true}: back to the lobby
    if (data && 'status' in data) take(data)
    else router.push('/fun/battle')
  }

  const ready = async (on: boolean) => {
    const { data, error: err } = await setBattleReady(token, m.id, on)
    if (err || !data) return setError(err ?? '')
    take(data)
  }

  const toggleSound = () => {
    setSoundOn(!sound)
    setSound(!sound)
  }

  const countdown = phase === 'countdown' ? Math.ceil(((m.turn?.opensAt ?? m.startsAt ?? now) - now) / 1000) : 0

  return (
    <div className="fixed inset-0 z-[90] flex flex-col overflow-hidden bg-battle-sky bg-gradient-to-b from-battle-sky to-battle-sky-2">
      {bg && <img src={bg} alt="" className="absolute inset-0 size-full object-cover opacity-90" />}
      <div className="relative z-10 flex items-center gap-2 px-3 pt-[max(env(safe-area-inset-top),10px)]">
        {ended || m.status === 'waiting' ? (
          <Link href={m.mode === 'stage' && m.stage ? `/fun/battle/region/${m.stage.region}` : '/fun/battle'} className="flex size-9 items-center justify-center rounded-full bg-white/15 text-white" aria-label="Quay lại">
            <ChevronLeftIcon className="size-5" />
          </Link>
        ) : (
          <button type="button" onClick={() => setConfirmLeave(true)} className="flex size-9 items-center justify-center rounded-full bg-white/15 text-white" aria-label="Bỏ trận">
            <ChevronLeftIcon className="size-5" />
          </button>
        )}
        <p className="min-w-0 flex-1 truncate text-center text-xs text-white/80">
          {m.stage ? `${m.stage.regionName} · Màn ${m.stage.stageNo}` : MODE_LABEL[m.mode]}
          {m.turn && !ended ? ` · Câu ${m.turn.qNo}/${m.qCount}` : ''}
        </p>
        <button type="button" onClick={toggleSound} className={`flex size-9 items-center justify-center rounded-full bg-white/15 ${sound ? 'text-white' : 'text-white/40'}`} aria-label={sound ? 'Tắt âm thanh' : 'Bật âm thanh'}>
          <MusicIcon className="size-4" />
        </button>
      </div>

      {m.status !== 'waiting' && (
        <div className="relative z-10 flex gap-4 px-3 pt-2">
          <SideHud side={m.me} align="left" />
          <SideHud side={m.opp} align="right" />
        </div>
      )}

      <div className="relative z-0 mx-auto w-full max-w-xl flex-1">
        {m.status === 'waiting' && m.room ? (
          <RoomPanel room={m.room} me={m.me} opp={m.opp} onReady={ready} onLeave={leave} />
        ) : (
          <>
            <div className="absolute bottom-[6%] left-[4%] w-[40%] max-w-56">
              <Fighter kind="fighters" artKey={m.me.fighter} pose={mePose} facing="right" label={m.me.fighterName ?? 'Bạn'} beat={poses.beat} />
            </div>
            <div className="absolute bottom-[6%] right-[4%] w-[40%] max-w-56">
              <Fighter kind={m.opp.kind === 'monster' ? 'monsters' : 'fighters'} artKey={m.opp.fighter} pose={oppPose} facing="left" label={m.opp.realName ?? 'Đối thủ'} beat={poses.beat} />
            </div>
            <MoveFx {...hitOnOpp} target="right" />
            <MoveFx {...hitOnMe} target="left" />
            {phase === 'countdown' && countdown > 0 && (
              <div className="absolute inset-0 flex items-center justify-center">
                <span key={countdown} className="text-7xl font-black text-white [-webkit-text-stroke:3px_var(--color-navy)] [paint-order:stroke_fill] animate-[battle-callout_1s_ease-out_forwards]">{countdown}</span>
              </div>
            )}
            {twoHumans && !ended && (
              <div className="absolute inset-x-0 top-2 flex flex-col items-center gap-1">
                {emotes.slice(-2).map(e => (
                  <span key={e.id} className={`rounded-full px-3 py-1 text-sm shadow-card ${e.mine ? 'self-start ml-4 bg-white text-ink' : 'self-end mr-4 bg-yellow text-ink'}`}>{e.text}</span>
                ))}
              </div>
            )}
          </>
        )}
      </div>

      {m.status !== 'waiting' && (
        <div className="relative z-10 mx-auto w-full max-w-xl px-3 pb-[max(env(safe-area-inset-bottom),12px)]">
          {error && <p className="mb-2 rounded-xl bg-red-soft px-3 py-2 text-xs text-red">{error}</p>}
          {ended && m.result ? (
            <ResultPanel match={m} coinName={coinName} />
          ) : (
            <>
              {(phase === 'question' || phase === 'reveal') && (
                <QuestionCard
                  turn={m.turn}
                  last={m.last}
                  phase={phase}
                  now={now}
                  picked={picked}
                  fogMs={m.stage?.fogMs ?? 0}
                  onPick={pick}
                  revealText={m.last ? revealLine(m.last, m.opp.name) : undefined}
                />
              )}
              {phase === 'question' && m.mode === 'stage' && (m.stage?.lifelinesLeft ?? 0) > 0 && !m.turn?.answered && (
                <div className="mt-2 flex justify-center gap-2">
                  <button type="button" onClick={() => lifeline('fifty')} className="rounded-full bg-white/90 px-3 py-1.5 text-xs font-semibold text-blue">50:50</button>
                  <button type="button" onClick={() => lifeline('time')} className="rounded-full bg-white/90 px-3 py-1.5 text-xs font-semibold text-blue">Thêm giờ</button>
                  <span className="self-center text-[11px] text-white/70">còn {m.stage?.lifelinesLeft} lượt</span>
                </div>
              )}
              {twoHumans && phase === 'question' && m.turn?.oppAnswered && <p className="mt-2 text-center text-xs text-white/80">{m.opp.name} đã chọn xong</p>}
              {twoHumans && (
                <div className="mt-2 flex justify-center gap-1.5 overflow-x-auto">
                  {EMOTE_KEYS.map(e => (
                    <button key={e.key} type="button" onClick={() => emote(e.key)} className="shrink-0 rounded-full bg-white/15 px-2.5 py-1 text-[11px] text-white">{e.text}</button>
                  ))}
                </div>
              )}
            </>
          )}
        </div>
      )}

      {confirmLeave && (
        <div className="absolute inset-0 z-20 flex items-end justify-center bg-navy/60 p-4 sm:items-center" role="dialog" aria-modal="true">
          <div className="w-full max-w-sm rounded-3xl bg-white p-5 text-center">
            <p className="text-base font-bold text-ink">Bỏ trận này?</p>
            <p className="mt-1 text-sm text-muted">{m.mode === 'stage' ? 'Bạn sẽ thua màn này.' : 'Bạn sẽ bị xử thua, đối thủ thắng.'}</p>
            <div className="mt-4 flex gap-2">
              <button type="button" onClick={() => setConfirmLeave(false)} className="flex-1 rounded-full border border-line py-2.5 text-sm font-semibold text-ink">Đấu tiếp</button>
              <button type="button" onClick={leave} className="flex-1 rounded-full bg-red py-2.5 text-sm font-semibold text-white">Bỏ trận</button>
            </div>
          </div>
        </div>
      )}
    </div>
  )
}
