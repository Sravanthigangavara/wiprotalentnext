import { useState } from 'react'
import StudentCard from './StudentCard.jsx'
import a from './data.js'

export default function App() {
  const [c, setC] = useState(0)
  const [m, setM] = useState(['', '', ''])
  const [q, setQ] = useState('')
  const t = m.reduce((x, y) => x + Number(y), 0)
  const ok = m.every(x => x !== '' && x >= 0 && x <= 100)

  return (
    <>
      <h2>Counter: {c}</h2>
      <button onClick={() => setC(c - 1)}>-</button>
      <button onClick={() => setC(c + 1)}>+</button>
      <button onClick={() => setC(0)}>Reset</button>

      <h2>Marks Calculator</h2>
      {m.map((v, i) => (
        <input key={i} type="number" min="0" max="100" value={v}
          onChange={e => setM(m.map((x, j) => j === i ? e.target.value : x))} />
      ))}
      {ok
        ? <p>Total: {t}, Average: {(t / 3).toFixed(2)}, {m.every(x => x >= 40) ? 'Pass' : 'Fail'}</p>
        : <p>Enter three marks from 0 to 100</p>}

      <h2>Search</h2>
      <input placeholder="Name" value={q} onChange={e => setQ(e.target.value)} />
      {a.filter(s => s.name.toLowerCase().includes(q.toLowerCase())).map(s => <StudentCard key={s.id} {...s} />)}
    </>
  )
}
