'use client'

import Link from 'next/link'
import { useCallback, useEffect, useState } from 'react'
import { useAuth } from '@/context/AuthContext'
import { ChevronLeftIcon } from '@/components/icons'
import BrandText from '@/components/fun/BrandText'
import BattleLobby from '@/components/fun/battle/BattleLobby'
import { getBattleLobby, type BattleLobby as Lobby } from '@/lib/api/battle'

export default function BattlePage() {
  const { token } = useAuth()
  const [lobby, setLobby] = useState<Lobby | null>(null)
  const [error, setError] = useState('')

  const load = useCallback(async () => {
    if (!token) return
    const { data, error: err } = await getBattleLobby(token)
    if (err || !data) return setError(err ?? 'Không tải được Võ đài Leo')
    setError('')
    setLobby(data)
  }, [token])

  useEffect(() => {
    // eslint-disable-next-line react-hooks/set-state-in-effect
    load()
  }, [load])

  return (
    <div className="mx-auto max-w-[720px] px-4 pb-28 pt-5 lg:px-0 lg:pb-12 lg:pt-8">
      <Link href="/fun" className="inline-flex min-h-11 items-center gap-1 text-sm font-bold text-text no-underline"><ChevronLeftIcon className="size-4" /> Vui học</Link>
      <h1 className="m-0 text-2xl font-black lg:text-3xl"><BrandText text="Võ đài Leo" /></h1>
      <p className="mt-1 text-sm text-muted">Trả lời đúng để ra đòn, đúng liền để tung chiêu mạnh. Câu càng khó càng nhiều giờ.</p>
      {error && <p className="mt-3 rounded-xl bg-warn-soft p-3 text-sm text-warn-text" role="alert">{error}</p>}
      {!error && !lobby && <div className="mt-4 h-60 animate-pulse rounded-2xl bg-surface" />}
      {lobby && !lobby.enabled && <p className="mt-4 rounded-xl bg-warn-soft p-3 text-sm text-warn-text">Võ đài Leo đang tạm nghỉ.</p>}
      {lobby && lobby.enabled && token && <div className="mt-4"><BattleLobby token={token} lobby={lobby} onChange={setLobby} /></div>}
    </div>
  )
}
