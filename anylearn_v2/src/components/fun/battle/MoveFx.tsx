'use client'

import type { CSSProperties } from 'react'
import type { BattleMove } from '@/lib/api/battle'
import { fxFor, isSpecial, MOVE_LABEL } from '@/lib/battle/rules'

const CALLOUT_TONE: Partial<Record<BattleMove, string>> = {
  kep: 'text-white',
  chuong: 'text-yellow',
  bao_sao: 'text-battle-ice',
  tuyet_ky: 'text-battle-flower',
}

const STARS = [
  ['-60px', '-50px'], ['70px', '-40px'], ['-40px', '60px'], ['55px', '55px'], ['0px', '-75px'], ['-80px', '5px'], ['85px', '10px'], ['10px', '80px'],
]

/**
 * The effect of one hit, drawn over the side that takes it: a sprite sheet when drawn (fx/{move}_sheet), else a CSS burst,
 * flying stars for the star storm, a screen flash for the ultimate, and the damage number floating up.
 */
export default function MoveFx({ move, damage, target, beat, heal = 0 }: { move: BattleMove | null; damage: number; target: 'left' | 'right'; beat: number; heal?: number }) {
  if (!move && damage <= 0 && heal <= 0) return null
  const fx = move ? fxFor(move) : null
  const big = isSpecial(move)
  const side = target === 'left' ? 'left-[4%]' : 'right-[4%]'
  return (
    <div key={beat} className="pointer-events-none absolute inset-0">
      {move === 'tuyet_ky' && <div className="absolute inset-0 bg-white animate-[battle-flash_.7s_ease-out_1]" />}
      <div className={`absolute bottom-[6%] aspect-square w-[40%] max-w-56 ${side}`}>
        {fx ? (
          <div className="battle-sprite battle-sprite-once size-full" style={{ backgroundImage: `url(${fx.src})`, '--frames': fx.frames, '--sprite-ms': '700ms' } as CSSProperties} />
        ) : move ? (
          <>
            <div className={`absolute inset-[25%] rounded-full ${big ? 'bg-yellow' : 'bg-white'} opacity-80 animate-[battle-burst_.55s_ease-out_forwards]`} />
            {move === 'bao_sao' && STARS.map(([dx, dy], i) => (
              <span
                key={i}
                className="absolute left-1/2 top-1/2 size-4 bg-yellow [clip-path:polygon(50%_0,61%_35%,98%_35%,68%_57%,79%_91%,50%_70%,21%_91%,32%_57%,2%_35%,39%_35%)] animate-[battle-star_.8s_ease-out_forwards]"
                style={{ '--dx': dx, '--dy': dy, animationDelay: `${i * 40}ms` } as CSSProperties}
              />
            ))}
          </>
        ) : null}
        {damage > 0 && (
          <span className={`absolute left-1/2 top-0 font-black tabular-nums text-white [-webkit-text-stroke:2px_var(--color-red)] [paint-order:stroke_fill] animate-[battle-float_1.1s_ease-out_forwards] ${big ? 'text-4xl' : 'text-2xl'}`}>
            −{damage}
          </span>
        )}
        {heal > 0 && (
          <span className="absolute left-1/2 top-8 text-xl font-black text-green [-webkit-text-stroke:2px_white] [paint-order:stroke_fill] animate-[battle-float_1.1s_ease-out_forwards]">
            +{heal}
          </span>
        )}
      </div>
      {move && move !== 'thuong' && move !== 'quai' && (
        <div className="absolute inset-x-0 top-[6%] flex justify-center">
          <span className={`rounded-2xl bg-navy/75 px-4 py-1 text-2xl font-black tracking-wide [-webkit-text-stroke:1px_rgba(0,0,0,.25)] animate-[battle-callout_1.3s_ease-out_forwards] ${CALLOUT_TONE[move] ?? 'text-white'} ${big ? 'sm:text-4xl' : ''}`}>
            {MOVE_LABEL[move]}!
          </span>
        </div>
      )}
    </div>
  )
}
