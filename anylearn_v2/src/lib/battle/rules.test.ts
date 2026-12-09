import { describe, expect, it } from 'vitest'
import type { BattleMatch, BattleResult, BattleTurn } from '@/lib/api/battle'
import { artFor, backgroundFor, comboPips, hpPercent, hpTone, msLeft, nextMove, outcomeTitle, phaseOf, revealLine, rewardLines, speedBand, timeShare } from './rules'

const turn = (over: Partial<BattleTurn> = {}): BattleTurn => ({
  qNo: 2, difficulty: 3, levelLabel: 'Vừa', seconds: 13, opensAt: 10_000, expiresAt: 23_000, cutMs: 0, answered: false, myAnswer: null, ...over,
})

const match = (over: Partial<BattleMatch> = {}): BattleMatch => ({
  id: 1, mode: 'bot', status: 'live', serverNow: 0, startsAt: 0, qCount: 15, revealMs: 2600,
  me: { name: 'Bạn', realName: 'An', kind: 'player', fighter: 'leo', hp: 200, hpMax: 200, combo: 0, bestCombo: 0 },
  opp: { name: 'Leo máy', realName: 'Leo máy', kind: 'bot', fighter: 'leo_lua', hp: 200, hpMax: 200, combo: 0, bestCombo: 0 },
  ...over,
})

describe('combo', () => {
  it('names the next big move', () => {
    expect(nextMove(0)).toEqual({ at: 3, move: 'kep' })
    expect(nextMove(4)).toEqual({ at: 5, move: 'chuong' })
    expect(nextMove(6)).toEqual({ at: 7, move: 'bao_sao' })
    expect(nextMove(7)).toEqual({ at: 10, move: 'tuyet_ky' })
    expect(nextMove(10)).toEqual({ at: 20, move: 'tuyet_ky' })
  })
  it('lights pips up to ten and starts again', () => {
    expect(comboPips(0)).toBe(0)
    expect(comboPips(4)).toBe(4)
    expect(comboPips(10)).toBe(10)
    expect(comboPips(12)).toBe(2)
  })
})

describe('health and time', () => {
  it('clamps health', () => {
    expect(hpPercent(50, 200)).toBe(25)
    expect(hpPercent(-5, 200)).toBe(0)
    expect(hpPercent(10, 0)).toBe(0)
    expect(hpTone(60)).toBe('ok')
    expect(hpTone(40)).toBe('mid')
    expect(hpTone(15)).toBe('low')
  })
  it('counts the time left', () => {
    expect(msLeft(turn(), 20_000)).toBe(3000)
    expect(msLeft(turn(), 30_000)).toBe(0)
    expect(timeShare(turn(), 10_000)).toBe(1)
    expect(timeShare(turn(), 23_000)).toBe(0)
    expect(speedBand(3000, 13000)).toBe('fast')
    expect(speedBand(8000, 13000)).toBe('mid')
    expect(speedBand(12000, 13000)).toBe('slow')
  })
})

describe('phases', () => {
  it('follows the match', () => {
    expect(phaseOf(match({ status: 'waiting' }), 0)).toBe('waiting')
    expect(phaseOf(match(), 0)).toBe('countdown')
    expect(phaseOf(match({ turn: turn({ qNo: 1 }) }), 5_000)).toBe('countdown')
    expect(phaseOf(match({ turn: turn() }), 5_000)).toBe('reveal')
    expect(phaseOf(match({ turn: turn() }), 12_000)).toBe('question')
    expect(phaseOf(match({ status: 'ended' }), 0)).toBe('ended')
  })
})

describe('texts', () => {
  it('titles the result', () => {
    const win: BattleResult = { outcome: 'win', ko: true }
    expect(outcomeTitle(win, 'bot')).toBe('Hạ gục! Bạn thắng')
    expect(outcomeTitle({ outcome: 'lose' }, 'stage')).toBe('Chưa qua màn')
    expect(outcomeTitle({ outcome: 'draw' }, 'live')).toBe('Hòa!')
  })
  it('lists rewards', () => {
    const lines = rewardLines({ outcome: 'win', coins: 5, flawless: true, rank: { rankBefore: 0, starsBefore: 1, starsGained: 2 } }, 'Leo Xu')
    expect(lines).toEqual(['+2 sao Leo rank (thắng tuyệt đối)', '+5 Leo Xu'])
    expect(rewardLines({ outcome: 'win', flagged: true, rank: { rankBefore: 0, starsBefore: 1, starsGained: 0 } }, 'Leo Xu'))
      .toEqual(['Trận có câu trả lời quá nhanh nên không tính sao'])
    expect(rewardLines({ outcome: 'win', stageStars: 3, chest: { coins: 50, items: ['Khiên'] } }, 'Leo Xu'))
      .toEqual(['3 sao màn chơi', 'Rương vùng: 50 Leo Xu, Khiên'])
  })
  it('describes a reveal', () => {
    const line = revealLine({
      qNo: 1, correctIndex: 0, explanation: null, resolvedAt: 0, first: 'me', heal: 0, note: null,
      me: { answer: 0, correct: true, ms: 2000, damage: 32, move: 'chuong' },
      opp: { answer: 1, correct: false, ms: 3000, damage: 0, move: null },
    }, 'Bọ Ngủ Gật')
    expect(line).toBe('Chưởng Leo −32')
  })
})

describe('art', () => {
  const assets = { 'fighters/leo_idle_sheet': 6, 'fighters/leo_attack': 1, 'bg/region_2': 1 }
  it('picks a sheet, then a still, then the idle', () => {
    expect(artFor('fighters', 'leo', 'idle', assets)).toEqual({ src: '/battle/fighters/leo_idle_sheet.webp', frames: 6 })
    expect(artFor('fighters', 'leo', 'attack', assets)).toEqual({ src: '/battle/fighters/leo_attack.webp', frames: 1 })
    expect(artFor('fighters', 'leo', 'hurt', assets)?.src).toBe('/battle/fighters/leo_idle_sheet.webp')
    expect(artFor('fighters', 'leo_lua', 'idle', assets)).toBeNull()
  })
  it('picks the background', () => {
    expect(backgroundFor({ mode: 'stage', stage: { region: 2 } as never }, assets)).toBe('/battle/bg/region_2.webp')
    expect(backgroundFor({ mode: 'bot' }, assets)).toBeNull()
  })
})
