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

/** A placeholder in Leo's shape (rounded body, big eyes, side ears, little feet, the open book) in the fighter's colour; monsters are round with horns. */
function FallbackBody({ kind, artKey, pose }: { kind: 'fighters' | 'monsters'; artKey: string | null | undefined; pose: Pose }) {
  const tone = kind === 'monsters' ? 'monster' : fighterTone(artKey)
  const fill = TONE_FILL[tone]
  const ko = pose === 'ko'
  const hurt = pose === 'hurt'
  const happy = pose === 'win' || pose === 'attack' || pose === 'special'
  const eyes = ko ? (
    <g className="stroke-ink" strokeWidth="3" strokeLinecap="round">
      <path d="M32 40 l9 9 M41 40 l-9 9" />
      <path d="M59 40 l9 9 M68 40 l-9 9" />
    </g>
  ) : (
    <g>
      <circle cx="37" cy="44" r="10" className="fill-white" />
      <circle cx="63" cy="44" r="10" className="fill-white" />
      <ellipse cx="38" cy="46" rx="5" ry={hurt ? 2 : 5} className="fill-ink" />
      <ellipse cx="62" cy="46" rx="5" ry={hurt ? 2 : 5} className="fill-ink" />
      {!hurt && <circle cx="39.5" cy="44" r="1.6" className="fill-white" />}
      {!hurt && <circle cx="63.5" cy="44" r="1.6" className="fill-white" />}
    </g>
  )
  if (kind === 'monsters') {
    return (
      <svg viewBox="0 0 100 100" className="size-full drop-shadow-[0_6px_6px_rgba(7,27,51,.35)]">
        <g className={fill}><path d="M28 30 L22 8 L40 24 Z" /><path d="M72 30 L78 8 L60 24 Z" /></g>
        <circle cx="50" cy="54" r="32" className={fill} />
        <ellipse cx="50" cy="92" rx="22" ry="4" className="fill-navy" opacity=".18" />
        {eyes}
        <path d={happy ? 'M42 66 Q50 73 58 66' : 'M43 68 Q50 64 57 68'} className="stroke-ink" strokeWidth="2.5" fill="none" strokeLinecap="round" />
      </svg>
    )
  }
  return (
    <svg viewBox="0 0 100 100" className="size-full drop-shadow-[0_6px_6px_rgba(7,27,51,.35)]">
      <ellipse cx="50" cy="95" rx="24" ry="3.5" className="fill-navy" opacity=".18" />
      <circle cx="38" cy="88" r="7" className={`${fill} stroke-ink`} strokeWidth="2" />
      <circle cx="62" cy="88" r="7" className={`${fill} stroke-ink`} strokeWidth="2" />
      <ellipse cx="14" cy="56" rx="7" ry="11" className={`${fill} stroke-ink`} strokeWidth="2" />
      <ellipse cx="86" cy="56" rx="7" ry="11" className={`${fill} stroke-ink`} strokeWidth="2" />
      <rect x="16" y="18" width="68" height="68" rx="26" className={fill} />
      <ellipse cx="34" cy="28" rx="12" ry="7" className="fill-white" opacity=".35" />
      {eyes}
      <ellipse cx="26" cy="58" rx="5" ry="3" className="fill-battle-flower" opacity=".6" />
      <ellipse cx="74" cy="58" rx="5" ry="3" className="fill-battle-flower" opacity=".6" />
      <path d={happy ? 'M42 58 Q50 66 58 58' : 'M43 60 Q50 64 57 60'} className="stroke-ink" strokeWidth="2.5" fill="none" strokeLinecap="round" />
      <path d="M36 68 L50 72 L64 68 L64 80 L50 84 L36 80 Z" className="fill-blue" />
      <path d="M50 72 L50 84" className="stroke-blue-dark" strokeWidth="1.5" />
    </svg>
  )
}
