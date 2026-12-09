import type { BattleLast, BattleMatch, BattleMode, BattleMove, BattleResult, BattleTurn } from '@/lib/api/battle'
import { BATTLE_ASSETS } from './assetManifest'

/** Pure helpers of Võ đài Leo (plan 23). Keep the move names in step with BattleRules on the server. */

export const MOVE_LABEL: Record<BattleMove, string> = {
  thuong: 'Đòn thường',
  kep: 'Đòn kép',
  chuong: 'Chưởng Leo',
  bao_sao: 'Bão sao',
  tuyet_ky: 'Tuyệt kỹ',
  quai: 'Quái đánh',
}

export const MODE_LABEL: Record<BattleMode, string> = {
  stage: 'Hành trình',
  ghost: 'Đấu hạng',
  bot: 'Đấu hạng',
  live: 'Đấu hạng trực tiếp',
  friend: 'Thách đấu bạn',
}

/** Moves worth a big callout (and an effect sheet). */
export const isSpecial = (move: BattleMove | null | undefined) => move === 'chuong' || move === 'bao_sao' || move === 'tuyet_ky'

/** The next big move and how many right answers in a row it needs. */
export function nextMove(combo: number): { at: number; move: BattleMove } {
  if (combo < 3) return { at: 3, move: 'kep' }
  if (combo < 5) return { at: 5, move: 'chuong' }
  if (combo < 7) return { at: 7, move: 'bao_sao' }
  const ten = Math.floor(combo / 10) * 10 + 10
  return { at: ten, move: 'tuyet_ky' }
}

/** Ten pips: how many are lit for a streak (a streak past 10 keeps counting from 0 towards the next ultimate). */
export function comboPips(combo: number): number {
  if (combo <= 0) return 0
  const rest = combo % 10
  return rest === 0 ? 10 : rest
}

export function hpPercent(hp: number, max: number): number {
  if (max <= 0) return 0
  return Math.max(0, Math.min(100, Math.round((hp * 100) / max)))
}

/** Tone of the health bar: green, then yellow under half, red under a fifth. */
export function hpTone(percent: number): 'ok' | 'mid' | 'low' {
  if (percent <= 20) return 'low'
  if (percent <= 50) return 'mid'
  return 'ok'
}

export type MatchPhase = 'waiting' | 'countdown' | 'question' | 'reveal' | 'ended'

/** What the match screen shows at server time `now`. */
export function phaseOf(m: BattleMatch, now: number): MatchPhase {
  if (m.status === 'waiting') return 'waiting'
  if (m.status === 'ended' || m.status === 'aborted') return 'ended'
  if (m.turn) return now < m.turn.opensAt ? (m.turn.qNo === 1 ? 'countdown' : 'reveal') : 'question'
  if (m.last) return 'reveal'
  return 'countdown'
}

/** Milliseconds left on the person's own clock (already shortened by a star storm or the wind). */
export const msLeft = (turn: BattleTurn, now: number) => Math.max(0, turn.expiresAt - now)

/** Share of the time left, 0..1, for the timer bar. */
export function timeShare(turn: BattleTurn, now: number): number {
  const total = turn.expiresAt - turn.opensAt
  if (total <= 0) return 0
  return Math.max(0, Math.min(1, (turn.expiresAt - now) / total))
}

/** Speed band of an answer `elapsed` ms after the question opened, as the server counts it (fast third, middle third). */
export function speedBand(elapsed: number, total: number): 'fast' | 'mid' | 'slow' {
  if (total <= 0) return 'slow'
  if (elapsed * 3 <= total) return 'fast'
  if (elapsed * 3 <= total * 2) return 'mid'
  return 'slow'
}

/** The fog of a fog boss hides one wrong-looking corner: the option index it covers, or null. */
export const foggedOption = (turn: BattleTurn | undefined) => (turn?.fog == null ? null : turn.fog)

/** The headline of the result screen. */
export function outcomeTitle(result: BattleResult, mode: BattleMode): string {
  if (result.outcome === 'draw') return 'Hòa!'
  if (mode === 'stage') return result.outcome === 'win' ? 'Qua màn!' : 'Chưa qua màn'
  if (result.outcome === 'win') return result.ko ? 'Hạ gục! Bạn thắng' : 'Bạn thắng!'
  return result.ko ? 'Bị hạ gục' : 'Thua sát nút'
}

/** Short lines under the result headline: stars, coins, rank change, chest. */
export function rewardLines(result: BattleResult, coinName: string): string[] {
  const out: string[] = []
  if (result.flagged && result.rank) out.push('Trận có câu trả lời quá nhanh nên không tính sao')
  if (result.stageStars) out.push(`${result.stageStars} sao màn chơi`)
  const r = result.rank
  if (r && !result.flagged) {
    if (r.starsGained > 0) out.push(`+${r.starsGained} sao Leo rank${result.flawless ? ' (thắng tuyệt đối)' : ''}`)
    else if (r.starsGained < 0) out.push(`${r.starsGained} sao Leo rank`)
    if (r.shieldUsed) out.push('Khiên giữ sao cho bạn')
    if (r.rankedUp && r.profile) out.push(`Lên hạng ${r.profile.rankName}!`)
    if (r.rankedDown && r.profile) out.push(`Xuống hạng ${r.profile.rankName}`)
  }
  if (result.coins) out.push(`+${result.coins} ${coinName}`)
  if (result.chest) {
    const parts = [result.chest.coins ? `${result.chest.coins} ${coinName}` : null, ...(result.chest.items ?? [])].filter(Boolean)
    if (parts.length) out.push(`Rương vùng: ${parts.join(', ')}`)
  }
  if (result.sticker) out.push('Nhận 1 sticker từ trùm')
  return out
}

/** The line under the question after it closes: who hit, how hard. */
export function revealLine(last: BattleLast, oppName: string): string {
  const parts: string[] = []
  if (last.me.correct) parts.push(`${MOVE_LABEL[last.me.move ?? 'thuong']} −${last.me.damage}`)
  else parts.push('Bạn trả lời sai')
  if (last.opp.damage > 0) parts.push(`${oppName} đánh −${last.opp.damage}`)
  if (last.heal > 0) parts.push(`${oppName} hồi ${last.heal}`)
  return parts.join(' · ')
}

// ------------------------------------------------------------------ fighters and art

/** Colour token of each fighter (tokens `battle-*` in globals.css). Unknown keys get Leo's green. */
const FIGHTER_TONE: Record<string, string> = {
  leo: 'leaf',
  leo_lua: 'fire',
  leo_bang: 'ice',
  leo_hoa: 'flower',
  leo_sam: 'thunder',
  leo_dem: 'night',
  leo_cau_vong: 'rainbow',
}
export const fighterTone = (key: string | null | undefined) => FIGHTER_TONE[key ?? ''] ?? 'leaf'

export type Pose = 'idle' | 'attack' | 'special' | 'hurt' | 'win' | 'ko'

export interface Art { src: string; frames: number }

/** The best picture for a fighter or monster in a pose: a sprite sheet, then a still, then the idle still, else null (SVG fallback). */
export function artFor(kind: 'fighters' | 'monsters', key: string | null | undefined, pose: Pose, assets: Record<string, number> = BATTLE_ASSETS): Art | null {
  if (!key) return null
  const tries = [`${kind}/${key}_${pose}_sheet`, `${kind}/${key}_${pose}`, `${kind}/${key}_idle_sheet`, `${kind}/${key}_idle`]
  for (const t of tries) {
    if (assets[t]) return { src: `/battle/${t}.webp`, frames: assets[t] }
  }
  return null
}

/** The effect sheet of a move or a boss skill, if drawn. */
export function fxFor(key: string, assets: Record<string, number> = BATTLE_ASSETS): Art | null {
  const t = `fx/${key}_sheet`
  return assets[t] ? { src: `/battle/${t}.webp`, frames: assets[t] } : null
}

/** Background of a region (0..7), the ranked arena or the friend room. */
export function backgroundFor(m: Pick<BattleMatch, 'mode' | 'stage'>, assets: Record<string, number> = BATTLE_ASSETS): string | null {
  const key = m.mode === 'stage' && m.stage ? `bg/region_${m.stage.region}` : m.mode === 'friend' ? 'bg/friend' : 'bg/ranked'
  return assets[key] ? `/battle/${key}.webp` : null
}

export const soundExists = (path: string, assets: Record<string, number> = BATTLE_ASSETS) => Boolean(assets[path])
