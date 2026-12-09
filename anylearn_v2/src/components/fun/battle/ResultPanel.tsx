import Link from 'next/link'
import type { BattleMatch } from '@/lib/api/battle'
import { outcomeTitle, rewardLines } from '@/lib/battle/rules'
import { StarIcon } from '@/components/icons'

/** The end of a match: headline, stars, rewards and where to go next. */
export default function ResultPanel({ match, coinName }: { match: BattleMatch; coinName: string }) {
  const r = match.result!
  const lines = rewardLines(r, coinName)
  const back = match.mode === 'stage' && match.stage ? `/fun/battle/region/${match.stage.region}` : '/fun/battle'
  const tone = r.outcome === 'win' ? 'text-green' : r.outcome === 'lose' ? 'text-red' : 'text-blue'
  return (
    <div className="rounded-3xl bg-white p-4 text-center shadow-raised">
      <p className={`text-2xl font-black ${tone}`}>{outcomeTitle(r, match.mode)}</p>
      {match.mode === 'stage' && r.outcome === 'win' && (
        <div className="mt-1 flex justify-center gap-1" aria-label={`${r.stageStars ?? 0} sao`}>
          {[1, 2, 3].map(i => <StarIcon key={i} filled className={`size-7 ${i <= (r.stageStars ?? 0) ? 'text-star' : 'text-line'}`} />)}
        </div>
      )}
      <p className="mt-1 text-xs text-muted">
        Đúng {r.right ?? 0}/{r.questionsPlayed ?? 0} câu · gây {r.damage ?? 0} sát thương · chuỗi dài nhất {r.bestCombo ?? 0}
      </p>
      {lines.length > 0 && (
        <ul className="mt-2 space-y-1 text-sm text-ink">
          {lines.map(l => <li key={l}>{l}</li>)}
        </ul>
      )}
      <div className="mt-4 flex gap-2">
        <Link href={`/fun/battle/history?review=${match.id}`} className="flex-1 rounded-full border border-line py-2.5 text-sm font-semibold text-ink no-underline">Xem lại câu hỏi</Link>
        <Link href={back} className="flex-1 rounded-full bg-green py-2.5 text-sm font-semibold text-white no-underline">{match.mode === 'stage' ? 'Về bản đồ' : 'Đấu tiếp'}</Link>
      </div>
    </div>
  )
}
