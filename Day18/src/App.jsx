import { useRef, useState } from 'react'

const init = { name: '', roll: '', email: '', dept: '', gender: '' }

export default function App() {
  const [f, setF] = useState(init)
  const [er, setEr] = useState({})
  const [out, setOut] = useState(null)
  const r = useRef(null)
  const set = e => setF({ ...f, [e.target.name]: e.target.value })

  function sub(e) {
    e.preventDefault()
    const x = {}
    for (const k in f) if (!f[k].trim()) x[k] = 'Required'
    if (f.email && !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(f.email)) x.email = 'Invalid email'
    if (f.roll && !/^[A-Za-z0-9]{5,12}$/.test(f.roll)) x.roll = 'Use 5-12 letters or digits'
    setEr(x)
    setOut(Object.keys(x).length ? null : { ...f, note: r.current.value })
  }

  return (
    <>
      <form onSubmit={sub} noValidate>
        {[['name', 'Student Name'], ['roll', 'Roll Number'], ['email', 'Email'], ['dept', 'Department']].map(([k, l]) => (
          <p key={k}>
            <input name={k} placeholder={l} value={f[k]} onChange={set} /> {er[k]}
          </p>
        ))}
        <p>
          {['Male', 'Female', 'Other'].map(g => (
            <label key={g}>
              <input type="radio" name="gender" value={g} checked={f.gender === g} onChange={set} />{g}
            </label>
          ))} {er.gender}
        </p>
        <p><input ref={r} defaultValue="" placeholder="Remarks (uncontrolled)" /></p>
        <button>Register</button>
      </form>
      {out && <pre>{JSON.stringify(out, null, 2)}</pre>}
    </>
  )
}
