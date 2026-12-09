'use client'

import type { CSSProperties } from 'react'
import { artFor, fighterTone, type Pose } from '@/lib/battle/rules'

/** Static class names per tone so Tailwind keeps them. */
const TONE_FILL: Record<string, string> = {
  leaf: 'fill-battle-leaf', fire: 'fill-battle-fire', ice: 'fill-battle-ice', flower: 'fill-battle-flower',
  thunder: 'fill-battle-thunder', night: 'fill-battle-night', rainbow: 'fill-battle-rainbow', monster: 'fill-battle-monster',
}

const POSE_ANIM: Record<Pose, string> = {
  idle: 'animate-[battle-bob_1.6s_ease-in-out_infinite]',
  attack: 'animate-[battle-lunge_.5s_ease-out_1]',
  special: 'animate-[battle-lunge_.7s_ease-out_1]',
  hurt: 'animate-[battle-hurt_.45s_ease-in-out_1]',
  win: 'animate-[battle-win_1.2s_ease-in-out_infinite]',
  ko: 'animate-[battle-ko_.6s_ease-in_forwards]',
}
const POSE_ANIM_LEFT: Partial<Record<Pose, string>> = {
  attack: 'animate-[battle-lunge-left_.5s_ease-out_1]',
  special: 'animate-[battle-lunge-left_.7s_ease-out_1]',
}

interface Props {
  kind: 'fighters' | 'monsters'
  artKey: string | null | undefined
  pose: Pose
  /** The right-hand side faces left (pictures are drawn facing right). */
  facing: 'right' | 'left'
  label: string
  /** Changes on every new action so the one-shot animation plays again. */
  beat?: number
  className?: string
}

/**
 * One fighter or monster on the stage: a sprite sheet when drawn, else a still picture, else a round SVG character in the
 * fighter's colour (so the game is playable before any art exists).
 */
export default function Fighter({ kind, artKey, pose, facing, label, beat = 0, className = '' }: Props) {
  const art = artFor(kind, artKey, pose)
  const anim = (facing === 'left' && POSE_ANIM_LEFT[pose]) || POSE_ANIM[pose]
  const flip = facing === 'left' ? '-scale-x-100' : ''
  return (
    <div key={`${pose}-${beat}`} className={`relative aspect-square ${anim} ${className}`} role="img" aria-label={label}>
      <div className={`size-full ${flip}`}>
        {art && art.frames > 1 && (
          <div className="battle-sprite size-full" style={{ backgroundImage: `url(${art.src})`, '--frames': art.frames } as CSSProperties} />
        )}
        {art && art.frames <= 1 && <img src={art.src} alt="" className="size-full object-contain" draggable={false} />}
        {!art && <FallbackBody kind={kind} artKey={artKey} pose={pose} />}
      </div>
    </div>
  )
}

/** A cute placeholder body: round, two eyes, cheeks; monsters get little horns. */
function FallbackBody({ kind, artKey, pose }: { kind: 'fighters' | 'monsters'; artKey: string | null | undefined; pose: Pose }) {
  const tone = kind === 'monsters' ? 'monster' : fighterTone(artKey)
  const ko = pose === 'ko'
  const hurt = pose === 'hurt'
  return (
    <svg viewBox="0 0 100 100" className="size-full drop-shadow-[0_6px_6px_rgba(7,27,51,.35)]">
      {kind === 'monsters' && (
        <g className={TONE_FILL[tone]}>
          <path d="M28 30 L22 8 L40 24 Z" />
          <path d="M72 30 L78 8 L60 24 Z" />
        </g>
      )}
      {kind === 'fighters' && (
        <g className={TONE_FILL[tone]} opacity=".85">
          {Array.from({ length: 10 }).map((_, i) => (
            <circle key={i} cx={50 + 36 * Math.cos((i / 10) * Math.PI * 2)} cy={52 + 36 * Math.sin((i / 10) * Math.PI * 2)} r="12" />
          ))}
        </g>
      )}
      <circle cx="50" cy="52" r="32" className={kind === 'monsters' ? TONE_FILL[tone] : 'fill-yellow'} />
      <ellipse cx="50" cy="88" rx="22" ry="5" className="fill-navy" opacity=".18" />
      {ko ? (
        <g className="stroke-ink" strokeWidth="3" strokeLinecap="round">
          <path d="M34 44 l8 8 M42 44 l-8 8" />
          <path d="M58 44 l8 8 M66 44 l-8 8" />
        </g>
      ) : (
        <g className="fill-ink">
          <ellipse cx="39" cy={hurt ? 50 : 48} rx="4.5" ry={hurt ? 2 : 6} />
          <ellipse cx="61" cy={hurt ? 50 : 48} rx="4.5" ry={hurt ? 2 : 6} />
          <circle cx="40.5" cy="46" r="1.6" className="fill-white" />
          <circle cx="62.5" cy="46" r="1.6" className="fill-white" />
        </g>
      )}
      <ellipse cx="32" cy="60" rx="5" ry="3" className="fill-battle-flower" opacity=".55" />
      <ellipse cx="68" cy="60" rx="5" ry="3" className="fill-battle-flower" opacity=".55" />
      <path d={pose === 'win' || pose === 'attack' || pose === 'special' ? 'M42 64 Q50 73 58 64' : 'M44 66 Q50 69 56 66'} className="stroke-ink" strokeWidth="2.5" fill="none" strokeLinecap="round" />
    </svg>
  )
}
