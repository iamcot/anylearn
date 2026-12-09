'use client'

import Link from 'next/link'
import { useRouter, useSearchParams } from 'next/navigation'
import { Suspense, useEffect, useRef, useState } from 'react'
import { useAuth } from '@/context/AuthContext'
import Fighter from '@/components/fun/battle/Fighter'
import { joinBattleQueue, leaveBattleQueue, pollBattleQueue, startBattleRanked, type RankedPrep } from '@/lib/api/battle'
import { play } from '@/lib/battle/sound'

/** Waiting for a live opponent of the same rank (±1 after 4 s, ±2 after 8 s); offers the ghost / bot match after a while. */
function QueueInner() {
  const { token } = useAuth()
  const router = useRouter()
  const sp = useSearchParams()
  const prep: RankedPrep = { mult: (sp.get('mult') as RankedPrep['mult']) || null, shield: sp.get('shield') === '1' }
  const [waited, setWaited] = useState(0)
  const [limit, setLimit] = useState(8)
  const [error, setError] = useState('')
  const joined = useRef(false)
  const done = useRef(false)

  useEffect(() => {
    if (!token || joined.current) return
    joined.current = true
    joinBattleQueue(token, prep).then(({ data, error: err }) => {
      if (err || !data) return setError(err ?? 'Không vào được hàng chờ')
      setLimit(data.queueWaitSeconds)
      if (data.matchId) { done.current = true; play('sfx/match_found'); router.replace(`/fun/battle/match/${data.matchId}`) }
    })
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [token])

  useEffect(() => {
    if (!token) return
    const id = setInterval(async () => {
      if (done.current) return
      const { data } = await pollBattleQueue(token)
      if (data?.matchId) {
        done.current = true
        play('sfx/match_found')
        router.replace(`/fun/battle/match/${data.matchId}`)
      } else if (data) setWaited(data.waitedSeconds ?? 0)
    }, 1000)
    return () => {
      clearInterval(id)
      if (!done.current) void leaveBattleQueue(token)
    }
  }, [token, router])

  const ghost = async () => {
    if (!token) return
    done.current = true
    await leaveBattleQueue(token)
    const { data, error: err } = await startBattleRanked(token, prep)
    if (err || !data) { done.current = false; return setError(err ?? 'Không vào được trận') }
    router.replace(`/fun/battle/match/${data.id}`)
  }

  return (
    <div className="fixed inset-0 z-[90] flex flex-col items-center justify-center gap-4 bg-gradient-to-b from-battle-sky to-battle-sky-2 px-6 text-center text-white">
      <div className="w-32"><Fighter kind="fighters" artKey="leo" pose="idle" facing="right" label="Leo" /></div>
      <p className="text-xl font-black">Đang tìm đối thủ…</p>
      <p className="text-sm text-white/75">Đã chờ {waited} giây · ưu tiên người cùng hạng</p>
      {waited >= limit && (
        <button type="button" onClick={ghost} className="rounded-full bg-yellow px-5 py-2.5 text-sm font-bold text-ink">Đấu với bóng hoặc Leo máy</button>
      )}
      {error && <p className="rounded-xl bg-red-soft px-3 py-2 text-sm text-red">{error}</p>}
      <Link href="/fun/battle" className="text-sm text-white/80 underline">Thôi, về sảnh</Link>
    </div>
  )
}

export default function BattleQueuePage() {
  return <Suspense fallback={null}><QueueInner /></Suspense>
}
