import type { BattleSide } from '@/lib/api/battle'
import { comboPips, hpPercent, hpTone, MOVE_LABEL, nextMove } from '@/lib/battle/rules'

const HP_BAR: Record<'ok' | 'mid' | 'low', string> = { ok: 'bg-green', mid: 'bg-yellow', low: 'bg-red' }

/** One side of the top bar: name, health bar with the number, ten combo pips and the next big move. */
export function SideHud({ side, align }: { side: BattleSide; align: 'left' | 'right' }) {
  const pct = hpPercent(side.hp, side.hpMax)
  const lit = comboPips(side.combo)
  const next = nextMove(side.combo)
  const right = align === 'right'
  return (
    <div className={`min-w-0 flex-1 ${right ? 'text-right' : ''}`}>
      <div className={`flex items-baseline gap-1.5 ${right ? 'flex-row-reverse' : ''}`}>
        <span className="truncate text-sm font-bold text-white">{side.name}</span>
        {side.kind === 'ghost' && <span className="shrink-0 rounded-full bg-white/15 px-1.5 text-[10px] text-white/80">bóng</span>}
        {side.kind === 'bot' && <span className="shrink-0 rounded-full bg-white/15 px-1.5 text-[10px] text-white/80">máy</span>}
      </div>
      <div className={`relative mt-1 h-3.5 overflow-hidden rounded-full bg-navy/70 ring-2 ring-white/25 ${right ? '-scale-x-100' : ''}`}>
        <div className={`h-full rounded-full transition-[width] duration-500 ${HP_BAR[hpTone(pct)]}`} style={{ width: `${pct}%` }} />
      </div>
      <div className={`mt-0.5 flex items-center gap-1 ${right ? 'flex-row-reverse' : ''}`}>
        <span className="text-[11px] tabular-nums text-white/85">{side.hp}/{side.hpMax}</span>
        <span className={`flex gap-0.5 ${right ? 'flex-row-reverse' : ''}`} aria-label={`Chuỗi đúng ${side.combo}`}>
          {Array.from({ length: 10 }).map((_, i) => (
            <span
              key={i}
              className={`size-1.5 rounded-full ${i < lit ? `bg-yellow ${i === lit - 1 ? 'animate-[battle-pip_.4s_ease-out_1]' : ''}` : 'bg-white/20'}`}
            />
          ))}
        </span>
      </div>
      {side.combo > 0 && (
        <p className="mt-0.5 truncate text-[10px] text-white/70">
          Chuỗi {side.combo} · còn {next.at - side.combo} câu ra {MOVE_LABEL[next.move]}
        </p>
      )}
    </div>
  )
}
