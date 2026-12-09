'use client'

import { useState } from 'react'
import type { BattleRoom, BattleSide } from '@/lib/api/battle'
import Fighter from './Fighter'

/** The waiting room of a friend match: the code to share, who is in, and the ready switch. */
export default function RoomPanel({ room, me, opp, onReady, onLeave }: {
  room: BattleRoom
  me: BattleSide
  opp: BattleSide
  onReady: (ready: boolean) => void
  onLeave: () => void
}) {
  const [copied, setCopied] = useState(false)
  const copy = async () => {
    try {
      await navigator.clipboard.writeText(room.code)
      setCopied(true)
      setTimeout(() => setCopied(false), 1500)
    } catch {
      // clipboard refused: the code is on screen anyway
    }
  }
  return (
    <div className="absolute inset-x-3 top-4 rounded-3xl bg-white p-4 text-center shadow-raised">
      <p className="text-sm text-muted">Mã phòng</p>
      <button type="button" onClick={copy} className="mt-1 text-5xl font-black tracking-[.3em] text-blue">{room.code}</button>
      <p className="text-xs text-muted">{copied ? 'Đã chép mã' : 'Chạm để chép, gửi mã cho bạn để vào phòng'}</p>
      <p className="mt-2 text-xs text-muted">{room.questions} câu · {room.levelLabel} · {room.hp} máu</p>
      <div className="mt-4 grid grid-cols-2 gap-3">
        <div className="rounded-2xl bg-surface p-2">
          <div className="mx-auto w-20"><Fighter kind="fighters" artKey={me.fighter} pose="idle" facing="right" label={me.fighterName ?? ''} /></div>
          <p className="truncate text-sm font-semibold text-ink">{me.realName}</p>
          <p className={`text-xs ${room.meReady ? 'text-green' : 'text-muted'}`}>{room.meReady ? 'Sẵn sàng' : 'Chưa sẵn sàng'}</p>
        </div>
        <div className="rounded-2xl bg-surface p-2">
          {room.oppJoined ? (
            <>
              <div className="mx-auto w-20"><Fighter kind="fighters" artKey={opp.fighter} pose="idle" facing="left" label={opp.fighterName ?? ''} /></div>
              <p className="truncate text-sm font-semibold text-ink">{opp.realName}</p>
              <p className={`text-xs ${room.oppReady ? 'text-green' : 'text-muted'}`}>{room.oppReady ? 'Sẵn sàng' : 'Chưa sẵn sàng'}</p>
            </>
          ) : (
            <p className="flex h-full items-center justify-center text-sm text-muted">Đang chờ bạn vào…</p>
          )}
        </div>
      </div>
      <div className="mt-4 flex gap-2">
        <button type="button" onClick={onLeave} className="flex-1 rounded-full border border-line py-2.5 text-sm font-semibold text-ink">{room.host ? 'Đóng phòng' : 'Rời phòng'}</button>
        <button
          type="button"
          disabled={!room.oppJoined}
          onClick={() => onReady(!room.meReady)}
          className={`flex-1 rounded-full py-2.5 text-sm font-semibold disabled:opacity-50 ${room.meReady ? 'bg-surface text-ink' : 'bg-green text-white'}`}
        >
          {room.meReady ? 'Hủy sẵn sàng' : 'Sẵn sàng'}
        </button>
      </div>
    </div>
  )
}
