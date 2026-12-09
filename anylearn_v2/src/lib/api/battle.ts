import { authFetch } from './client'
import type { Energy, QuizProfile } from './quiz'

/** Võ đài Leo (plan 23). Every call needs a login; the screens poll `getBattle` while a match runs. */

export type BattleMode = 'stage' | 'ghost' | 'bot' | 'live' | 'friend'
export type BattleMove = 'thuong' | 'kep' | 'chuong' | 'bao_sao' | 'tuyet_ky' | 'quai'
export type BattleSkill = 'fog' | 'wind' | 'stone' | 'heal'
export type StageKind = 'normal' | 'elite' | 'boss'

export interface BattleFighter { key: string; name: string; open: boolean; unlockRank: string; chosen: boolean }

export interface BattleRegionSummary {
  region: number
  name: string
  rankName: string
  rankKey: string
  open: boolean
  stages: number
  cleared: number
  stars: number
  maxStars: number
  chest: boolean
}

export interface BattleLobby {
  enabled: boolean
  modes: Record<'ranked' | 'stage' | 'live' | 'friend', boolean>
  coinName: string
  coins: number
  rank: QuizProfile
  energy: Energy
  items: Record<'mult2' | 'mult3' | 'shield' | 'fifty' | 'time', { label: string; qty: number }>
  fighters: BattleFighter[]
  stats: { matches: number; wins: number; losses: number; bestCombo: number; specials: number; ultimates: number }
  regions: BattleRegionSummary[]
  rankedEnergy: number
  rankedHp: number
  rankedQuestions: number
  queueWaitSeconds: number
  winCoins: number
  winRewardsLeft: number
  seconds: number[]
  activeMatchId: number | null
  emotes: { key: string; text: string }[]
}

export interface BattleStage {
  id: number
  region: number
  regionName: string
  stageNo: number
  kind: StageKind
  monsterKey: string
  monsterName: string
  skill: BattleSkill | null
  skillText: string | null
  hp: number
  questions: number
  energy: number
  stars?: number
  open?: boolean
  lifelinesLeft?: number
  fogMs?: number
}

export interface BattleRegion {
  region: number
  name: string
  rankName: string
  open: boolean
  stages: BattleStage[]
  chest: boolean
  chestCoins: number
  energy: Energy
}

export interface BattleSide {
  name: string
  realName: string | null
  kind: 'player' | 'monster' | 'ghost' | 'bot'
  fighter: string | null
  fighterName?: string
  hp: number
  hpMax: number
  combo: number
  bestCombo: number
}

export interface BattleTurn {
  qNo: number
  difficulty: number
  levelLabel: string
  seconds: number
  opensAt: number
  expiresAt: number
  cutMs: number
  answered: boolean
  myAnswer: number | null
  oppAnswered?: boolean
  body?: string
  options?: string[]
  topicLabel?: string
  hidden?: number[]
  fog?: number
}

export interface BattleSideResult { answer: number | null; correct: boolean; ms: number | null; damage: number; move: BattleMove | null }

export interface BattleLast {
  qNo: number
  correctIndex: number
  explanation: string | null
  resolvedAt: number
  me: BattleSideResult
  opp: BattleSideResult
  first: 'me' | 'opp' | null
  heal: number
  note: string | null
}

export interface BattleRankResult {
  rankBefore: number
  starsBefore: number
  starsGained: number
  rankedUp?: boolean
  rankedDown?: boolean
  guardLost?: boolean
  shieldUsed?: boolean
  profile?: QuizProfile
}

export interface BattleResult {
  outcome: 'win' | 'lose' | 'draw'
  ko?: boolean
  flagged?: boolean
  bestCombo?: number
  coins?: number
  rank?: BattleRankResult
  flawless?: boolean
  stageStars?: number
  firstClear?: boolean
  sticker?: { name?: string } | null
  chest?: { coins?: number; items?: string[] }
  questionsPlayed?: number
  right?: number
  damage?: number
}

export interface BattleRoom {
  code: string
  host: boolean
  meReady: boolean
  oppReady: boolean
  oppJoined: boolean
  questions: number
  level: number
  levelLabel: string
  hp: number
}

export interface BattleEmote { id: number; mine: boolean; text: string; at: number }

export interface BattleMatch {
  id: number
  mode: BattleMode
  status: 'waiting' | 'live' | 'ended' | 'aborted'
  serverNow: number
  startsAt: number | null
  qCount: number
  revealMs: number
  me: BattleSide
  opp: BattleSide
  stage?: BattleStage
  room?: BattleRoom
  turn?: BattleTurn
  last?: BattleLast
  nextOpensAt?: number
  result?: BattleResult
  emotes?: BattleEmote[]
}

export interface BattleQueue { waiting: boolean; matchId?: number; waitedSeconds?: number; queueWaitSeconds: number }

export interface BattleHistoryRow { id: number; mode: BattleMode; outcome: 'win' | 'lose' | 'draw'; opponent: string | null; endedAt: number }

export interface BattleReviewRow {
  qNo: number
  body: string
  options: string[]
  correctIndex: number
  explanation: string | null
  difficulty: number
  levelLabel: string
  mine: number | null
  mineCorrect: boolean
}

export interface RankedPrep { mult?: 'mult2' | 'mult3' | null; shield?: boolean }

const json = (body: unknown): RequestInit => ({ method: 'POST', body: JSON.stringify(body ?? {}) })

export const getBattleLobby = (token: string) => authFetch<BattleLobby>('/battle/lobby', token)
export const getBattleRegion = (token: string, region: number) => authFetch<BattleRegion>(`/battle/region/${region}`, token)
export const setBattleFighter = (token: string, fighter: string) =>
  authFetch<BattleLobby>('/battle/fighter', token, { method: 'PUT', body: JSON.stringify({ fighter }) })
export const startBattleStage = (token: string, stageId: number) => authFetch<BattleMatch>(`/battle/stage/${stageId}/start`, token, json({}))
export const startBattleRanked = (token: string, prep: RankedPrep) => authFetch<BattleMatch>('/battle/ranked', token, json(prep))
export const joinBattleQueue = (token: string, prep: RankedPrep) => authFetch<BattleQueue>('/battle/queue', token, json(prep))
export const pollBattleQueue = (token: string) => authFetch<BattleQueue>('/battle/queue', token)
export const leaveBattleQueue = (token: string) => authFetch<BattleQueue>('/battle/queue', token, { method: 'DELETE' })
export const createBattleRoom = (token: string, room: { questions: number; level: number; hp: number }) =>
  authFetch<BattleMatch>('/battle/room', token, json(room))
export const joinBattleRoom = (token: string, code: string) => authFetch<BattleMatch>('/battle/room/join', token, json({ code }))
export const setBattleReady = (token: string, id: number, ready: boolean) => authFetch<BattleMatch>(`/battle/match/${id}/ready`, token, json({ ready }))
export const leaveBattle = (token: string, id: number) => authFetch<BattleMatch>(`/battle/match/${id}/leave`, token, json({}))
export const getBattle = (token: string, id: number, since?: number) =>
  authFetch<BattleMatch>(`/battle/match/${id}${since ? `?since=${since}` : ''}`, token)
export const answerBattle = (token: string, id: number, qNo: number, option: number | null, away: boolean) =>
  authFetch<BattleMatch>(`/battle/match/${id}/answer`, token, json({ qNo, option, away }))
export const battleLifeline = (token: string, id: number, item: 'fifty' | 'time') =>
  authFetch<BattleMatch>(`/battle/match/${id}/lifeline`, token, json({ item }))
export const sendBattleEmote = (token: string, id: number, key: string) => authFetch<BattleMatch>(`/battle/match/${id}/emote`, token, json({ key }))
export const getBattleHistory = (token: string) => authFetch<BattleHistoryRow[]>('/battle/history', token)
export const getBattleReview = (token: string, id: number) =>
  authFetch<{ id: number; mode: BattleMode; questions: BattleReviewRow[] }>(`/battle/match/${id}/review`, token)
