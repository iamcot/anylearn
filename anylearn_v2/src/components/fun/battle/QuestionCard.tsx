'use client'

import type { BattleLast, BattleTurn } from '@/lib/api/battle'
import { msLeft, timeShare } from '@/lib/battle/rules'

const LABELS = ['A', 'B', 'C', 'D']

interface Props {
  turn?: BattleTurn
  last?: BattleLast
  phase: 'question' | 'reveal'
  now: number
  picked: number | null
  fogMs: number
  onPick: (option: number) => void
  /** Shown under the options while the reveal runs. */
  revealText?: string
}

/** The question with the difficulty timer and the four options; during the reveal it shows the right answer. */
export default function QuestionCard({ turn, last, phase, now, picked, fogMs, onPick, revealText }: Props) {
  if (phase === 'question' && turn?.options) {
    const left = msLeft(turn, now)
    const share = timeShare(turn, now)
    const urgent = left <= 3000
    const answered = turn.answered || picked != null
    const mine = turn.myAnswer ?? picked
    const fogOn = turn.fog != null && now < turn.opensAt + fogMs
    return (
      <div className="rounded-3xl bg-white p-3 shadow-raised sm:p-4">
        <div className="flex items-center gap-2 text-xs text-muted">
          <span className="rounded-full bg-blue-soft px-2 py-0.5 font-semibold text-blue">Câu {turn.qNo}</span>
          <span>{turn.levelLabel}</span>
          {turn.topicLabel && <span className="truncate">· {turn.topicLabel}</span>}
          <span className={`ml-auto tabular-nums text-base font-black ${urgent ? 'text-red animate-[battle-timer-pulse_.5s_ease-in-out_infinite]' : 'text-ink'}`}>
            {Math.ceil(left / 1000)}s
          </span>
        </div>
        <div className="mt-2 h-1.5 overflow-hidden rounded-full bg-line">
          <div className={`h-full rounded-full ${urgent ? 'bg-red' : share > 2 / 3 ? 'bg-green' : 'bg-yellow'}`} style={{ width: `${share * 100}%` }} />
        </div>
        {turn.cutMs > 0 && <p className="mt-1 text-[11px] text-red">Bị mất {Math.round(turn.cutMs / 1000)} giây vì đòn của đối thủ</p>}
        <p className="mt-2 text-[15px] font-semibold leading-snug text-ink sm:text-base">{turn.body}</p>
        <div className="mt-3 grid grid-cols-1 gap-2 sm:grid-cols-2">
          {turn.options.map((o, i) => {
            const hidden = turn.hidden?.includes(i)
            const chosen = mine === i
            const fogged = fogOn && turn.fog === i
            return (
              <button
                key={i}
                type="button"
                disabled={answered || hidden || left <= 0}
                onClick={() => onPick(i)}
                className={`relative flex min-h-12 items-center gap-2 overflow-hidden rounded-2xl border-2 px-3 py-2 text-left text-sm transition active:scale-[.98] ${
                  chosen ? 'border-blue bg-blue-soft text-blue' : hidden ? 'border-line bg-bg text-subtle line-through' : 'border-line bg-white text-ink hover:border-blue'
                }`}
              >
                <span className={`flex size-6 shrink-0 items-center justify-center rounded-full text-xs font-bold ${chosen ? 'bg-blue text-white' : 'bg-surface text-muted'}`}>{LABELS[i]}</span>
                <span className="min-w-0">{o}</span>
                {fogged && (
                  <span className="absolute inset-0 flex items-center justify-center bg-surface/95 text-xs text-muted animate-[battle-fog_1.2s_ease-in-out_infinite]">
                    Sương mù…
                  </span>
                )}
              </button>
            )
          })}
        </div>
        {answered && <p className="mt-2 text-center text-xs text-muted">Đã chọn, chờ ra đòn…</p>}
      </div>
    )
  }
  if (phase === 'reveal' && last && turn?.options == null) {
    return (
      <div className="rounded-3xl bg-white p-3 shadow-raised sm:p-4">
        <p className={`text-sm font-bold ${last.me.correct ? 'text-green' : 'text-red'}`}>
          {last.me.correct ? 'Chính xác!' : last.me.answer == null ? 'Hết giờ!' : 'Chưa đúng rồi'}
          <span className="ml-2 font-normal text-muted">Đáp án {LABELS[last.correctIndex]}</span>
        </p>
        {revealText && <p className="mt-1 text-sm text-ink">{revealText}</p>}
        {last.note && <p className="mt-1 text-xs text-muted">{last.note}</p>}
        {last.explanation && <p className="mt-2 line-clamp-3 text-xs text-muted">{last.explanation}</p>}
      </div>
    )
  }
  return null
}
