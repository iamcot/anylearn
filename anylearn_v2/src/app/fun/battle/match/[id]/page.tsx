'use client'

import { use, useEffect, useState } from 'react'
import { useAuth } from '@/context/AuthContext'
import MatchScreen from '@/components/fun/battle/MatchScreen'
import { getCoins } from '@/lib/api/fun'

export default function BattleMatchPage({ params }: { params: Promise<{ id: string }> }) {
  const { id } = use(params)
  const { token } = useAuth()
  const [coinName, setCoinName] = useState('Leo Xu')

  useEffect(() => {
    if (!token) return
    getCoins(token).then(({ data }) => { if (data?.coinName) setCoinName(data.coinName) })
  }, [token])

  // the match screen covers the page; lock the page scroll behind it
  useEffect(() => {
    const before = document.body.style.overflow
    document.body.style.overflow = 'hidden'
    return () => { document.body.style.overflow = before }
  }, [])

  if (!token) return null
  return <MatchScreen token={token} matchId={Number(id)} coinName={coinName} />
}
