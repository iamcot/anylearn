import { Alert, Button, Card, Col, Input, InputNumber, Row, Select, Statistic, Switch, Table, Tabs, Tag, Typography, message } from 'antd'
import { ArrowLeftOutlined } from '@ant-design/icons'
import { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query'
import client from '../api/client'
import NumberSettingsForm from '../components/NumberSettingsForm'

const MODES = { stage: 'Hành trình', ghost: 'Đấu hạng (bóng)', bot: 'Đấu hạng (Leo máy)', live: 'Đấu hạng trực tiếp', friend: 'Thách đấu bạn' }
const KINDS = { normal: ['Thường', 'default'], elite: ['Tinh anh', 'blue'], boss: ['Trùm', 'purple'] }

/** Võ đài Leo (plan 23): numbers, the 48 stages of the journey, and the week's totals. */
export default function FunBattle() {
  const navigate = useNavigate()
  const qc = useQueryClient()
  const settingsQ = useQuery({ queryKey: ['admin-battle-settings'], queryFn: () => client.get('/admin/battle/settings').then(r => r.data?.data ?? null) })
  const overviewQ = useQuery({ queryKey: ['admin-battle-overview'], queryFn: () => client.get('/admin/battle/overview').then(r => r.data?.data ?? null), refetchInterval: 60000 })
  const stagesQ = useQuery({ queryKey: ['admin-battle-stages'], queryFn: () => client.get('/admin/battle/stages').then(r => r.data?.data ?? null) })
  const [stages, setStages] = useState([])
  const [region, setRegion] = useState(0)
  useEffect(() => { if (stagesQ.data) setStages(stagesQ.data.stages) }, [stagesQ.data])

  const saveSettings = async numbers => {
    const res = (await client.put('/admin/battle/settings', { numbers })).data
    if (res.resultCode !== 1) throw new Error(res.message)
    qc.setQueryData(['admin-battle-settings'], res.data)
    return res.data
  }
  const saveStage = useMutation({
    mutationFn: s => client.put(`/admin/battle/stages/${s.id}`, s).then(r => r.data),
    onSuccess: res => {
      if (res.resultCode !== 1) return message.error(res.message)
      message.success('Đã lưu màn')
      qc.setQueryData(['admin-battle-stages'], res.data)
    },
  })

  const o = overviewQ.data
  const regions = stagesQ.data?.regions ?? []
  const skills = stagesQ.data?.skills ?? {}
  const setStage = (id, field, value) => setStages(prev => prev.map(s => (s.id === id ? { ...s, [field]: value } : s)))
  const num = (s, field, min, max) => <InputNumber size="small" style={{ width: 76 }} min={min} max={max} value={s[field]} onChange={v => setStage(s.id, field, v ?? min)} />
  const cleared = Object.fromEntries((o?.stages ?? []).map(x => [x.id, x.cleared]))

  return (
    <div style={{ padding: 24 }}>
      <Button icon={<ArrowLeftOutlined />} onClick={() => navigate('/fun-events')}>Vui học</Button>
      <Typography.Title level={4} style={{ marginTop: 12 }}>Võ đài Leo</Typography.Title>
      <Alert type="info" showIcon style={{ marginBottom: 16 }}
        message="Đấu trắc nghiệm đối kháng: trả lời đúng ra đòn, chuỗi đúng 3/5/7/10 ra Đòn kép, Chưởng Leo, Bão sao, Tuyệt kỹ. Đấu hạng dùng chung sao Leo rank. Đấu trực tiếp và thách đấu bạn là tương tác giữa người chơi: bật / tắt từng chế độ ở Cài đặt > Công tắc, cả game ở Vui học > Mở dần từng game (battle)." />

      <Row gutter={16} style={{ marginBottom: 16 }}>
        <Col xs={12} md={4}><Statistic title="Người chơi" value={o?.players ?? 0} /></Col>
        <Col xs={12} md={4}><Statistic title="Trận hôm nay" value={o?.matchesToday ?? 0} /></Col>
        <Col xs={12} md={4}><Statistic title="Trận 7 ngày" value={o?.matches7d ?? 0} /></Col>
        <Col xs={12} md={4}><Statistic title="Trực tiếp / bạn bè 7 ngày" value={`${o?.live7d ?? 0} / ${o?.friend7d ?? 0}`} /></Col>
        <Col xs={12} md={4}><Statistic title="Trận bị gắn cờ 7 ngày" value={o?.flagged7d ?? 0} /></Col>
        <Col xs={12} md={4}><Statistic title="Leo Xu phát 7 ngày" value={o?.coins7d ?? 0} /></Col>
      </Row>

      <Tabs items={[
        {
          key: 'stages', label: 'Màn chơi',
          children: (
            <Card loading={stagesQ.isLoading}>
              <Select value={region} onChange={setRegion} style={{ width: 260, marginBottom: 12 }}
                options={regions.map((name, i) => ({ value: i, label: `Vùng ${i + 1}: ${name}` }))} />
              <Table rowKey="id" size="small" pagination={false} scroll={{ x: 1000 }} dataSource={stages.filter(s => s.region === region)} columns={[
                { title: 'Màn', render: (_, s) => <span>{s.stage_no} <Tag color={KINDS[s.kind]?.[1]}>{KINDS[s.kind]?.[0]}</Tag></span> },
                { title: 'Quái', render: (_, s) => <Input size="small" style={{ width: 160 }} value={s.monster_name} onChange={e => setStage(s.id, 'monster_name', e.target.value)} /> },
                { title: 'Kỹ năng', render: (_, s) => (
                  <Select size="small" style={{ width: 200 }} value={s.skill ?? ''} onChange={v => setStage(s.id, 'skill', v)}
                    options={[{ value: '', label: 'Không có' }, ...Object.entries(skills).map(([k, t]) => ({ value: k, label: t }))]} />
                ) },
                { title: 'Máu', render: (_, s) => num(s, 'hp', 20, 2000) },
                { title: 'Số câu', render: (_, s) => num(s, 'questions', 3, 30) },
                { title: 'Sát thương', render: (_, s) => num(s, 'damage', 0, 200) },
                { title: 'Năng lượng', render: (_, s) => num(s, 'energy', 0, 30) },
                { title: 'Người qua', render: (_, s) => cleared[s.id] ?? 0 },
                { title: 'Bật', render: (_, s) => <Switch checked={s.active === 1} onChange={v => setStage(s.id, 'active', v ? 1 : 0)} /> },
                { title: '', render: (_, s) => <Button size="small" type="primary" loading={saveStage.isPending} onClick={() => saveStage.mutate(s)}>Lưu</Button> },
              ]} />
              <Typography.Paragraph type="secondary" style={{ marginTop: 8 }}>
                Người chơi có 100 máu (đổi ở Cài đặt). Quái chỉ đánh khi người chơi trả lời sai; muốn qua màn phải hạ hết máu quái trong số câu đã đặt. Màn sau mở khi qua màn trước; vùng mở theo hạng cao nhất từng đạt ở Leo rank.
              </Typography.Paragraph>
            </Card>
          ),
        },
        {
          key: 'settings', label: 'Cài đặt',
          children: <NumberSettingsForm settings={settingsQ.data} onSave={saveSettings} />,
        },
        {
          key: 'stats', label: 'Thống kê',
          children: (
            <Card>
              <Table rowKey="mode" size="small" pagination={false} dataSource={o?.modes ?? []} columns={[
                { title: 'Chế độ (7 ngày)', dataIndex: 'mode', render: m => MODES[m] ?? m },
                { title: 'Trận xong', dataIndex: 'matches' },
                { title: 'Bên 1 thắng', dataIndex: 'p1Wins' },
              ]} />
              <Typography.Paragraph type="secondary" style={{ marginTop: 8 }}>
                Bên 1 là người bắt đầu trận (hoặc chủ phòng). Ở đấu hạng với bóng / Leo máy, tỉ lệ thắng nên quanh 50-60%; cao quá thì tăng tỉ lệ đúng của Leo máy hoặc máu đấu hạng.
                Trận bỏ dở 7 ngày: {o?.aborted7d ?? 0}. Tuyệt kỹ đã tung: {o?.ultimates ?? 0}.
              </Typography.Paragraph>
            </Card>
          ),
        },
      ]} />
    </div>
  )
}
