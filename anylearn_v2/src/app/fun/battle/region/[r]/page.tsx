'use client'

import Link from 'next/link'
import { useRouter } from 'next/navigation'
import { use, useCallback, useEffect, useState } from 'react'
import { useAuth } from '@/context/AuthContext'
import { ChevronLeftIcon, LockIcon, StarIcon } from '@/components/icons'
import Fighter from '@/components/fun/battle/Fighter'
import { getBattleRegion, startBattleStage, type BattleRegion } from '@/lib/api/battle'

const KIND_LABEL = { normal: '', elite: 'Tinh anh', boss: 'Trùm' } as const

export default function BattleRegionPage({ params }: { params: Promise<{ r: string }> }) {
  const { r } = use(params)
  const { token } = useAuth()
  const router = useRouter()
  const [region, setRegion] = useState<BattleRegion | null>(null)
  const [error, setError] = useState('')
  const [busy, setBusy] = useState(false)

  const load = useCallback(async () => {
    if (!token) return
    const { data, error: err } = await getBattleRegion(token, Number(r))
    if (err || !data) return setError(err ?? 'Không tải được vùng này')
    setRegion(data)
  }, [token, r])

  useEffect(() => {
    // eslint-disable-next-line react-hooks/set-state-in-effect
    load()
  }, [load])

  const start = async (stageId: number) => {
    if (!token) return
    setBusy(true)
    setError('')
    const { data, error: err } = await startBattleStage(token, stageId)
    setBusy(false)
    if (err || !data) return setError(err ?? 'Không vào được màn')
    router.push(`/fun/battle/match/${data.id}`)
  }

  return (
    <div className="mx-auto max-w-[720px] px-4 pb-28 pt-5 lg:px-0 lg:pb-12 lg:pt-8">
      <Link href="/fun/battle" className="inline-flex min-h-11 items-center gap-1 text-sm font-bold text-text no-underline"><ChevronLeftIcon className="size-4" /> Võ đài Leo</Link>
      {region && (
        <>
          <h1 className="m-0 text-2xl font-black text-ink">{region.name}</h1>
          <p className="text-sm text-muted">Vùng của hạng {region.rankName} · năng lượng {region.energy.value}/{region.energy.max}</p>
          <p className="mt-1 text-xs text-muted">
            {region.chest ? 'Đã mở rương vùng.' : `Đủ 3 sao mọi màn để mở rương vùng (${region.chestCoins} Leo Xu và vật phẩm).`}
          </p>
          <ol className="relative mt-5 space-y-3 before:absolute before:bottom-6 before:left-9 before:top-6 before:w-1 before:rounded-full before:bg-line">
            {region.stages.map(s => (
              <li key={s.id} className={`relative flex items-center gap-3 rounded-3xl border p-3 ${s.kind === 'boss' ? 'border-battle-monster bg-surface' : 'border-line bg-white'} ${s.open ? '' : 'opacity-60'}`}>
                <div className="relative w-14 shrink-0">
                  <Fighter kind="monsters" artKey={s.monsterKey} pose="idle" facing="left" label={s.monsterName} />
                </div>
                <div className="min-w-0 flex-1">
                  <p className="text-xs text-muted">Màn {s.stageNo}{KIND_LABEL[s.kind] ? ` · ${KIND_LABEL[s.kind]}` : ''}</p>
                  <p className="truncate text-sm font-bold text-ink">{s.monsterName}</p>
                  <p className="text-[11px] text-muted">{s.hp} máu · {s.questions} câu · {s.energy} năng lượng</p>
                  {s.skillText && <p className="text-[11px] text-battle-monster">{s.skillText}</p>}
                  <div className="mt-0.5 flex gap-0.5">
                    {[1, 2, 3].map(i => <StarIcon key={i} filled className={`size-3.5 ${i <= (s.stars ?? 0) ? 'text-star' : 'text-line'}`} />)}
                  </div>
                </div>
                {s.open ? (
                  <button type="button" disabled={busy} onClick={() => start(s.id)} className="shrink-0 rounded-full bg-green px-4 py-2 text-sm font-bold text-white disabled:opacity-50">
                    {(s.stars ?? 0) > 0 ? 'Đấu lại' : 'Vào đấu'}
                  </button>
                ) : <LockIcon className="size-5 shrink-0 text-muted" />}
              </li>
            ))}
          </ol>
        </>
      )}
      {error && <p className="mt-3 rounded-xl bg-red-soft px-3 py-2 text-sm text-red">{error}</p>}
    </div>
  )
}
