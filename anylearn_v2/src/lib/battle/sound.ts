'use client'

import { BATTLE_ASSETS } from './assetManifest'

/**
 * Sounds of Võ đài Leo. Files live in public/battle/{sfx,voice,music} (made by scripts/battle_assets.py); a sound that was
 * not made yet is skipped silently. The switch is per device (localStorage `battle:sound`).
 */

const KEY = 'battle:sound'
const cache = new Map<string, HTMLAudioElement>()
let music: HTMLAudioElement | null = null
let musicKey: string | null = null

export function soundOn(): boolean {
  if (typeof window === 'undefined') return false
  return window.localStorage.getItem(KEY) !== 'off'
}

export function setSoundOn(on: boolean) {
  window.localStorage.setItem(KEY, on ? 'on' : 'off')
  if (!on) stopMusic()
}

function audio(path: string): HTMLAudioElement | null {
  if (!BATTLE_ASSETS[path]) return null
  let a = cache.get(path)
  if (!a) {
    a = new Audio(`/battle/${path}.mp3`)
    a.preload = 'auto'
    cache.set(path, a)
  }
  return a
}

/** Plays a short sound (`sfx/hit`) or an announcer line (`voice/v_ko`); overlapping plays restart it. */
export function play(path: string, volume = 0.8) {
  if (!soundOn()) return
  const a = audio(path)
  if (!a) return
  try {
    a.currentTime = 0
    a.volume = volume
    void a.play().catch(() => {})
  } catch {
    // a browser that blocks sound before the first tap: nothing to do
  }
}

/** Loops one music track (`music/m_battle`); calling it again with the same key keeps it going. */
export function playMusic(path: string, volume = 0.35) {
  if (!soundOn() || musicKey === path) return
  stopMusic()
  const a = audio(path)
  if (!a) return
  a.loop = true
  a.volume = volume
  music = a
  musicKey = path
  void a.play().catch(() => {})
}

export function stopMusic() {
  if (music) {
    music.pause()
    music.currentTime = 0
  }
  music = null
  musicKey = null
}

/** Sound + announcer of a move. */
export function moveSound(move: string | null | undefined) {
  if (!move) return
  if (move === 'thuong' || move === 'quai') return play('sfx/hit')
  play(`sfx/${move}`)
  if (move !== 'kep') play(`voice/v_${move}`, 1)
}
