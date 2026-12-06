import { useMemo, useState } from 'react'
import { Bar, BarChart, CartesianGrid, ResponsiveContainer, Tooltip, XAxis, YAxis } from 'recharts'
import { FlaskConical, LayoutDashboard, TestTube2 } from 'lucide-react'

type SampleRow = {
  id: number
  sampleCode: string
  sampleType: string
  status: string
}

type Summary = {
  totalSamples: number
  totalExperiments: number
  totalEquipment: number
  totalQualityRecords: number
  totalDocuments: number
  totalNotifications: number
}

const API_BASE = '/api'

export default function App() {
  const [token, setToken] = useState('')
  const [email, setEmail] = useState('admin@labnexus.local')
  const [password, setPassword] = useState('Admin@123')
  const [samples, setSamples] = useState<SampleRow[]>([])
  const [summary, setSummary] = useState<Summary | null>(null)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  const chartData = useMemo(() => ([
    { name: 'Registered', value: samples.filter(s => s.status === 'REGISTERED').length },
    { name: 'In Testing', value: samples.filter(s => s.status === 'IN_TESTING').length },
    { name: 'Completed', value: samples.filter(s => s.status === 'COMPLETED').length },
  ]), [samples])

  async function login() {
    setLoading(true)
    setError('')
    try {
      const res = await fetch(`${API_BASE}/auth/login`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ email, password }),
      })
      if (!res.ok) throw new Error('Login failed')
      const data = await res.json()
      setToken(data.token)
    } catch (e: any) {
      setError(e?.message || 'Login error')
    } finally {
      setLoading(false)
    }
  }

  async function loadData() {
    if (!token) return
    setLoading(true)
    setError('')
    try {
      const [samplesRes, summaryRes] = await Promise.all([
        fetch(`${API_BASE}/samples`, { headers: { Authorization: `Bearer ${token}` } }),
        fetch(`${API_BASE}/dashboard/summary`, { headers: { Authorization: `Bearer ${token}` } }),
      ])
      if (!samplesRes.ok) throw new Error('Failed to load samples')
      if (!summaryRes.ok) throw new Error('Failed to load dashboard summary')
      const samplesData = await samplesRes.json()
      const summaryData = await summaryRes.json()
      setSamples(samplesData)
      setSummary(summaryData)
    } catch (e: any) {
      setError(e?.message || 'Error')
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="min-h-screen bg-slate-50 text-slate-900">
      <div className="mx-auto max-w-7xl p-6">
        <div className="mb-6 flex items-center gap-3">
          <FlaskConical className="h-8 w-8 text-cyan-700" />
          <div>
            <h1 className="text-2xl font-semibold">LabNexus</h1>
            <p className="text-sm text-slate-600">Enterprise Laboratory Information Management System</p>
          </div>
        </div>

        <div className="grid gap-6 lg:grid-cols-3">
          <section className="rounded-xl border bg-white p-5 shadow-sm">
            <h2 className="mb-4 flex items-center gap-2 text-lg font-medium"><LayoutDashboard className="h-5 w-5" /> Sign in</h2>
            <label className="mb-2 block text-sm">Email</label>
            <input className="mb-3 w-full rounded-md border px-3 py-2" value={email} onChange={e => setEmail(e.target.value)} />
            <label className="mb-2 block text-sm">Password</label>
            <input type="password" className="mb-4 w-full rounded-md border px-3 py-2" value={password} onChange={e => setPassword(e.target.value)} />
            <button onClick={login} className="w-full rounded-md bg-cyan-700 px-4 py-2 text-white hover:bg-cyan-800" disabled={loading}>
              {loading ? 'Please wait...' : 'Login'}
            </button>
            {token && <p className="mt-3 text-xs text-emerald-700">Authenticated</p>}
          </section>

          <section className="rounded-xl border bg-white p-5 shadow-sm lg:col-span-2">
            <div className="mb-4 flex items-center justify-between">
              <h2 className="flex items-center gap-2 text-lg font-medium"><TestTube2 className="h-5 w-5" /> Samples</h2>
              <button onClick={loadData} className="rounded-md border px-3 py-2 text-sm hover:bg-slate-100" disabled={!token || loading}>Load Data</button>
            </div>
            {error && <p className="mb-3 text-sm text-red-600">{error}</p>}
            <div className="mb-4 grid grid-cols-3 gap-3">
              <div className="rounded-lg bg-slate-100 p-3"><p className="text-xs text-slate-600">Total Samples</p><p className="text-xl font-semibold">{summary?.totalSamples ?? '-'}</p></div>
              <div className="rounded-lg bg-slate-100 p-3"><p className="text-xs text-slate-600">Total Experiments</p><p className="text-xl font-semibold">{summary?.totalExperiments ?? '-'}</p></div>
              <div className="rounded-lg bg-slate-100 p-3"><p className="text-xs text-slate-600">Total Equipment</p><p className="text-xl font-semibold">{summary?.totalEquipment ?? '-'}</p></div>
              <div className="rounded-lg bg-slate-100 p-3"><p className="text-xs text-slate-600">Quality Records</p><p className="text-xl font-semibold">{summary?.totalQualityRecords ?? '-'}</p></div>
              <div className="rounded-lg bg-slate-100 p-3"><p className="text-xs text-slate-600">Documents</p><p className="text-xl font-semibold">{summary?.totalDocuments ?? '-'}</p></div>
              <div className="rounded-lg bg-slate-100 p-3"><p className="text-xs text-slate-600">Notifications</p><p className="text-xl font-semibold">{summary?.totalNotifications ?? '-'}</p></div>
            </div>
            <div className="overflow-x-auto">
              <table className="min-w-full text-sm">
                <thead>
                  <tr className="border-b text-left text-slate-600">
                    <th className="py-2">Code</th>
                    <th className="py-2">Type</th>
                    <th className="py-2">Status</th>
                  </tr>
                </thead>
                <tbody>
                  {samples.map(s => (
                    <tr key={s.id} className="border-b last:border-0">
                      <td className="py-2">{s.sampleCode}</td>
                      <td className="py-2">{s.sampleType}</td>
                      <td className="py-2">{s.status}</td>
                    </tr>
                  ))}
                  {samples.length === 0 && (
                    <tr><td colSpan={3} className="py-3 text-slate-500">No sample data loaded.</td></tr>
                  )}
                </tbody>
              </table>
            </div>
          </section>
        </div>

        <section className="mt-6 rounded-xl border bg-white p-5 shadow-sm">
          <h2 className="mb-4 text-lg font-medium">Sample Status Overview</h2>
          <div className="h-72">
            <ResponsiveContainer width="100%" height="100%">
              <BarChart data={chartData}>
                <CartesianGrid strokeDasharray="3 3" />
                <XAxis dataKey="name" />
                <YAxis allowDecimals={false} />
                <Tooltip />
                <Bar dataKey="value" fill="#0f766e" />
              </BarChart>
            </ResponsiveContainer>
          </div>
        </section>
      </div>
    </div>
  )
}
