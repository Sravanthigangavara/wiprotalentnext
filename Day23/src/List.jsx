import { useEffect, useState } from 'react'

export default function List({ u }) {
  const [a, setA] = useState(null)
  const [er, setEr] = useState('')

  useEffect(() => {
    fetch(u)
      .then(r => {
        if (!r.ok) throw new Error('Request failed: ' + r.status)
        return r.json()
      })
      .then(setA)
      .catch(e => setEr(e.message))
  }, [u])

  if (er) return <p>{er}</p>
  if (!a) return <p>Loading...</p>
  return a.map((x, i) => <pre key={i}>{JSON.stringify(x)}</pre>)
}
