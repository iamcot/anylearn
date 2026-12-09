'use client'

import Link from 'next/link'
import { useRouter } from 'next/navigation'
import { useState } from 'react'
import CoinIcon from '@/components/fun/CoinIcon'
import RankBadge from '@/components/fun/quiz/RankBadge'
import { LockIcon, StarIcon } from '@/components/icons'
import {
  createBattleRoom, joinBattleRoom, setBattleFighter, startBattleRanked,
  type BattleLobby as Lobby, type RankedPrep,
} from '@/lib/api/battle'
import Fighter from './Fighter'

/** The lobby of Võ đài Leo: fighter, rank and energy, the three ways to play and the region map. */
export default function BattleLobby({ token, lobby, onChange }: { token: string; lobby: Lobby; onChange: (l: Lobby) => void }) {
  const router = useRouter()
  const [busy, setBusy] = useState(false)
  const [error, setError] = useState('')
  const [prep, setPrep] = useState<RankedPrep>({ mult: null, shield: false })
  const [code, setCode] = useState('')
  const [roomOpen, setRoomOpen] = useState(false)
  const [room, setRoom] = useState({ questions: 10, level: 0, hp: 150 })
  const chosen = lobby.fighters.find(f => f.chosen) ?? lobby.fighters[0]
  const enoughEnergy = lobby.energy.value >= lobby.rankedEnergy

  const run = async (fn: () => Promise<{ data: { id: number } | null; error?: string }>) => {
    setBusy(true)
    setError('')
    const { data, error: err } = await fn()
    setBusy(false)
    if (err || !data) return setError(err ?? 'Không vào được trận')
    router.push(`/fun/battle/match/${data.id}`)
  }

  const pickFighter = async (key: string) => {
    const { data, error: err } = await setBattleFighter(token, key)
    if (err || !data) return setError(err ?? '')
    onChange(data)
  }

  const toggleMult = (k: 'mult2' | 'mult3') => setPrep(p => ({ ...p, mult: p.mult === k ? null : k }))

  return (
    <div className="space-y-4">
      {lobby.activeMatchId && (
        <Link href={`/fun/battle/match/${lobby.activeMatchId}`} className="block rounded-2xl bg-yellow px-4 py-3 text-sm font-semibold text-ink no-underline">
          Bạn đang có một trận chưa xong · Vào tiếp
        </Link>
      )}

      <section className="flex items-center gap-3 rounded-3xl bg-gradient-to-br from-battle-sky to-battle-sky-2 p-4 text-white">
        <div className="w-24 shrink-0"><Fighter kind="fighters" artKey={chosen?.key} pose="idle" facing="right" label={chosen?.name ?? ''} /></div>
        <div className="min-w-0 flex-1">
          <p className="text-lg font-black">{chosen?.name}</p>
          <div className="mt-1 flex items-center gap-2">
            <RankBadge rankKey={lobby.rank.rankKey} className="size-7" />
            <span className="text-sm">{lobby.rank.rankName} · {lobby.rank.stars}{lobby.rank.needed ? `/${lobby.rank.needed}` : ''} sao</span>
          </div>
          <p className="mt-1 text-xs text-white/75">Năng lượng {lobby.energy.value}/{lobby.energy.max} · <CoinIcon className="inline size-3.5" /> {lobby.coins} {lobby.coinName}</p>
          <p className="mt-1 text-xs text-white/75">{lobby.stats.wins} thắng / {lobby.stats.matches} trận · chuỗi dài nhất {lobby.stats.bestCombo}</p>
        </div>
      </section>

      <section>
        <h2 className="text-sm font-bold text-ink">Chọn nhân vật</h2>
        <div className="mt-2 flex gap-2 overflow-x-auto pb-1">
          {lobby.fighters.map(f => (
            <button
              key={f.key}
              type="button"
              disabled={!f.open}
              onClick={() => pickFighter(f.key)}
              className={`relative w-20 shrink-0 rounded-2xl border-2 p-1 text-center ${f.chosen ? 'border-green bg-green-soft' : 'border-line bg-white'} ${f.open ? '' : 'opacity-60'}`}
            >
              <Fighter kind="fighters" artKey={f.key} pose="idle" facing="right" label={f.name} />
              <span className="block truncate text-[11px] font-semibold text-ink">{f.name}</span>
              {!f.open && (
                <span className="absolute inset-x-1 top-1 flex items-center justify-center gap-0.5 rounded-full bg-navy/80 px-1 text-[9px] text-white">
                  <LockIcon className="size-2.5" /> {f.unlockRank}
                </span>
              )}
            </button>
          ))}
        </div>
      </section>

      {lobby.modes.ranked && (
        <section className="rounded-3xl border border-line bg-white p-4">
          <div className="flex items-baseline justify-between">
            <h2 className="text-base font-bold text-ink">Đấu hạng</h2>
            <span className="text-xs text-muted">{lobby.rankedEnergy} năng lượng · {lobby.rankedQuestions} câu · {lobby.rankedHp} máu</span>
          </div>
          <p className="mt-1 text-xs text-muted">
            Thắng +1 sao Leo rank (thắng tuyệt đối hoặc kết bằng Tuyệt kỹ +2), thua như trả lời sai. Còn {lobby.winRewardsLeft} lần nhận {lobby.winCoins} {lobby.coinName} hôm nay.
          </p>
          <div className="mt-3 flex flex-wrap gap-2">
            {(['mult2', 'mult3'] as const).map(k => (
              <button key={k} type="button" disabled={lobby.items[k].qty <= 0} onClick={() => toggleMult(k)}
                className={`rounded-full border px-3 py-1 text-xs disabled:opacity-40 ${prep.mult === k ? 'border-yellow bg-warn-soft text-warn-text' : 'border-line text-text'}`}>
                {lobby.items[k].label} ({lobby.items[k].qty})
              </button>
            ))}
            <button type="button" disabled={lobby.items.shield.qty <= 0} onClick={() => setPrep(p => ({ ...p, shield: !p.shield }))}
              className={`rounded-full border px-3 py-1 text-xs disabled:opacity-40 ${prep.shield ? 'border-blue bg-blue-soft text-blue' : 'border-line text-text'}`}>
              {lobby.items.shield.label} ({lobby.items.shield.qty})
            </button>
          </div>
          <div className="mt-3 grid grid-cols-2 gap-2">
            <button type="button" disabled={busy || !enoughEnergy} onClick={() => run(() => startBattleRanked(token, prep))}
              className="rounded-full bg-green py-3 text-sm font-bold text-white disabled:opacity-50">Đấu ngay</button>
            {lobby.modes.live ? (
              <Link href={`/fun/battle/queue?mult=${prep.mult ?? ''}&shield=${prep.shield ? 1 : 0}`}
                className={`rounded-full border-2 border-green py-2.5 text-center text-sm font-bold text-green no-underline ${enoughEnergy ? '' : 'pointer-events-none opacity-50'}`}>
                Tìm người đấu
              </Link>
            ) : <span />}
          </div>
          {!enoughEnergy && <p className="mt-2 text-xs text-red">Cần {lobby.rankedEnergy} năng lượng. Hồi 1 sau {Math.ceil(lobby.energy.nextInSeconds / 60)} phút.</p>}
          <p className="mt-2 text-[11px] text-muted">&quot;Đấu ngay&quot; gặp bóng của một người cùng hạng (lượt chơi thật đã ghi lại) hoặc Leo máy.</p>
        </section>
      )}

      {lobby.modes.friend && (
        <section className="rounded-3xl border border-line bg-white p-4">
          <h2 className="text-base font-bold text-ink">Thách đấu bạn</h2>
          <p className="mt-1 text-xs text-muted">Không mất năng lượng, không tính sao. Tạo phòng rồi gửi mã 4 số cho bạn.</p>
          <div className="mt-3 flex gap-2">
            <input value={code} onChange={e => setCode(e.target.value.replace(/\D/g, '').slice(0, 4))} inputMode="numeric" placeholder="Mã phòng"
              className="min-w-0 flex-1 rounded-full border border-line px-4 py-2 text-center text-lg tracking-[.3em] text-ink placeholder:text-sm placeholder:tracking-normal" />
            <button type="button" disabled={busy || code.length !== 4} onClick={() => run(() => joinBattleRoom(token, code))}
              className="rounded-full bg-blue px-4 text-sm font-semibold text-white disabled:opacity-50">Vào phòng</button>
          </div>
          {roomOpen ? (
            <div className="mt-3 space-y-2 rounded-2xl bg-surface p-3 text-sm">
              <Choice label="Số câu" value={room.questions} options={[[5, '5'], [10, '10'], [15, '15']]} onPick={v => setRoom(r => ({ ...r, questions: v }))} />
              <Choice label="Độ khó" value={room.level} options={[[0, 'Theo hạng'], [1, 'Rất dễ'], [2, 'Dễ'], [3, 'Vừa'], [4, 'Khó'], [5, 'Rất khó']]} onPick={v => setRoom(r => ({ ...r, level: v }))} />
              <Choice label="Máu" value={room.hp} options={[[100, '100'], [150, '150'], [200, '200']]} onPick={v => setRoom(r => ({ ...r, hp: v }))} />
              <button type="button" disabled={busy} onClick={() => run(() => createBattleRoom(token, room))} className="w-full rounded-full bg-green py-2.5 font-semibold text-white">Tạo phòng</button>
            </div>
          ) : (
            <button type="button" onClick={() => setRoomOpen(true)} className="mt-2 w-full rounded-full border border-line py-2.5 text-sm font-semibold text-ink">Tạo phòng mới</button>
          )}
        </section>
      )}

      {lobby.modes.stage && (
        <section>
          <h2 className="text-base font-bold text-ink">Hành trình Võ đài</h2>
          <p className="text-xs text-muted">8 vùng theo 8 hạng Leo rank. Mỗi vùng 6 màn, màn cuối là trùm có kỹ năng riêng.</p>
          <div className="mt-2 grid grid-cols-2 gap-2 sm:grid-cols-4">
            {lobby.regions.map(r => (
              <Link key={r.region} href={r.open ? `/fun/battle/region/${r.region}` : '#'} aria-disabled={!r.open}
                className={`relative rounded-2xl border p-3 no-underline ${r.open ? 'border-line bg-white' : 'pointer-events-none border-line bg-bg opacity-70'}`}>
                <div className="flex items-center gap-2">
                  <RankBadge rankKey={r.rankKey} className="size-7" />
                  <span className="text-[11px] text-muted">{r.rankName}</span>
                </div>
                <p className="mt-1 text-sm font-bold leading-tight text-ink">{r.name}</p>
                <p className="mt-1 flex items-center gap-1 text-xs text-muted">
                  <StarIcon filled className="size-3.5 text-star" /> {r.stars}/{r.maxStars} · {r.cleared}/{r.stages} màn
                </p>
                {!r.open && <span className="absolute right-2 top-2 text-muted"><LockIcon className="size-4" /></span>}
              </Link>
            ))}
          </div>
        </section>
      )}

      {error && <p className="rounded-xl bg-red-soft px-3 py-2 text-sm text-red">{error}</p>}
      <Link href="/fun/battle/history" className="block text-center text-sm text-blue">Lịch sử trận đấu</Link>
    </div>
  )
}

function Choice({ label, value, options, onPick }: { label: string; value: number; options: [number, string][]; onPick: (v: number) => void }) {
  return (
    <div className="flex flex-wrap items-center gap-1.5">
      <span className="w-14 text-xs text-muted">{label}</span>
      {options.map(([v, t]) => (
        <button key={v} type="button" onClick={() => onPick(v)}
          className={`rounded-full border px-2.5 py-0.5 text-xs ${v === value ? 'border-green bg-green-soft text-green-dark' : 'border-line bg-white text-text'}`}>{t}</button>
      ))}
    </div>
  )
}
