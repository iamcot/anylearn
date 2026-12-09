'use client'

import Link from 'next/link'
import { useSearchParams } from 'next/navigation'
import { Suspense, useEffect, useState } from 'react'
import { useAuth } from '@/context/AuthContext'
import { ChevronLeftIcon } from '@/components/icons'
import { getBattleHistory, getBattleReview, type BattleHistoryRow, type BattleReviewRow } from '@/lib/api/battle'
import { MODE_LABEL } from '@/lib/battle/rules'

const OUTCOME = { win: ['Thắng', 'text-green'], lose: ['Thua', 'text-red'], draw: ['Hòa', 'text-blue'] } as const
const LABELS = ['A', 'B', 'C', 'D']

function HistoryInner() {
  const { token } = useAuth()
  const sp = useSearchParams()
  const [rows, setRows] = useState<BattleHistoryRow[] | null>(null)
  const [open, setOpen] = useState<number | null>(sp.get('review') ? Number(sp.get('review')) : null)
  const [review, setReview] = useState<BattleReviewRow[] | null>(null)

  useEffect(() => {
    if (!token) return
    getBattleHistory(token).then(({ data }) => setRows(data ?? []))
  }, [token])

  useEffect(() => {
    if (!token || open == null) return
    // eslint-disable-next-line react-hooks/set-state-in-effect
    setReview(null)
    getBattleReview(token, open).then(({ data }) => setReview(data?.questions ?? []))
  }, [token, open])

  return (
    <div className="mx-auto max-w-[720px] px-4 pb-28 pt-5 lg:px-0 lg:pb-12 lg:pt-8">
      <Link href="/fun/battle" className="inline-flex min-h-11 items-center gap-1 text-sm font-bold text-text no-underline"><ChevronLeftIcon className="size-4" /> Võ đài Leo</Link>
      <h1 className="m-0 text-2xl font-black text-ink">Lịch sử trận đấu</h1>
      {rows && rows.length === 0 && <p className="mt-4 text-sm text-muted">Chưa có trận nào.</p>}
      <ul className="mt-4 space-y-2">
        {rows?.map(r => (
          <li key={r.id} className="rounded-2xl border border-line bg-white">
            <button type="button" onClick={() => setOpen(open === r.id ? null : r.id)} className="flex w-full items-center gap-3 p-3 text-left">
              <span className={`w-12 text-sm font-bold ${OUTCOME[r.outcome][1]}`}>{OUTCOME[r.outcome][0]}</span>
              <span className="min-w-0 flex-1">
                <span className="block truncate text-sm text-ink">{r.opponent ?? 'Đối thủ'}</span>
                <span className="text-xs text-muted">{MODE_LABEL[r.mode]} · {new Date(r.endedAt).toLocaleString('vi-VN', { hour: '2-digit', minute: '2-digit', day: '2-digit', month: '2-digit' })}</span>
              </span>
              <span className="text-xs text-blue">{open === r.id ? 'Thu gọn' : 'Xem câu hỏi'}</span>
            </button>
            {open === r.id && (
              <div className="space-y-3 border-t border-line p-3">
                {!review && <p className="text-xs text-muted">Đang tải…</p>}
                {review?.map(q => (
                  <div key={q.qNo} className="text-sm">
                    <p className="font-semibold text-ink">Câu {q.qNo} · <span className="font-normal text-muted">{q.levelLabel}</span></p>
                    <p className="text-ink">{q.body}</p>
                    <p className="mt-1 text-xs">
                      <span className="text-green">Đáp án {LABELS[q.correctIndex]}: {q.options[q.correctIndex]}</span>
                      {!q.mineCorrect && <span className="ml-2 text-red">Bạn: {q.mine == null ? 'hết giờ' : `${LABELS[q.mine]}. ${q.options[q.mine]}`}</span>}
                    </p>
                    {q.explanation && <p className="mt-0.5 text-xs text-muted">{q.explanation}</p>}
                  </div>
                ))}
              </div>
            )}
          </li>
        ))}
      </ul>
    </div>
  )
}

export default function BattleHistoryPage() {
  return <Suspense fallback={null}><HistoryInner /></Suspense>
}
