import { useEffect, useState } from 'react'

const U = '/api/students'
const init = { studentName: '', department: '', email: '', marks: '' }

async function req(u, m = 'GET', b) {
  const r = await fetch(u, { method: m, headers: { 'Content-Type': 'application/json' }, body: b && JSON.stringify(b) })
  if (!r.ok) throw new Error('Request failed: ' + r.status)
  const t = await r.text()
  return t && JSON.parse(t)
}

export default function Students() {
  const [a, setA] = useState([])
  const [f, setF] = useState(init)
  const [id, setId] = useState(null)
  const [q, setQ] = useState('')
  const [load, setLoad] = useState(true)
  const [er, setEr] = useState('')

  async function run(g) {
    setLoad(true)
    setEr('')
    try {
      if (g) await g()
      setA(await req(U))
    } catch (e) {
      setEr(e.message)
    }
    setLoad(false)
  }

  useEffect(() => { run() }, [])

  function sub(e) {
    e.preventDefault()
    run(async () => {
      await req(id ? U + '/' + id : U, id ? 'PUT' : 'POST', { ...f, marks: Number(f.marks) })
      setF(init)
      setId(null)
    })
  }

  return (
    <>
      <form onSubmit={sub}>
        {Object.keys(init).map(k => (
          <input key={k} placeholder={k} required value={f[k] ?? ''}
            type={k === 'marks' ? 'number' : k === 'email' ? 'email' : 'text'}
            min="0" max="100" onChange={e => setF({ ...f, [k]: e.target.value })} />
        ))}
        <button disabled={load}>{id ? 'Update' : 'Register'}</button>
      </form>
      <input placeholder="Search by name" value={q} onChange={e => setQ(e.target.value)} />
      {load && <p>Loading...</p>}
      {er && <p style={{ color: 'red' }}>{er}</p>}
      <table border="1">
        <tbody>
          {a.filter(s => (s.studentName ?? '').toLowerCase().includes(q.toLowerCase())).map(s => (
            <tr key={s.studentId}>
              <td>{s.studentName}</td><td>{s.department}</td><td>{s.email}</td><td>{s.marks}</td>
              <td>
                <button onClick={() => { setId(s.studentId); setF({ studentName: s.studentName, department: s.department, email: s.email, marks: s.marks }) }}>Edit</button>
                <button onClick={() => run(() => req(U + '/' + s.studentId, 'DELETE'))}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </>
  )
}
