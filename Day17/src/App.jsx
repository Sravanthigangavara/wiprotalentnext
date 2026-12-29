import { Component, useEffect, useRef, useState } from 'react'

class Old extends Component {
  componentDidMount() { console.log('mounted') }
  componentDidUpdate() { console.log('updated') }
  componentWillUnmount() { console.log('unmounted') }
  render() { return <p>Class: {this.props.v}</p> }
}

function New({ v }) {
  const f = useRef(true)

  useEffect(() => {
    console.log('hook mounted')
    return () => {
      f.current = true
      console.log('hook unmounted')
    }
  }, [])

  useEffect(() => {
    if (f.current) f.current = false
    else console.log('hook updated')
  }, [v])

  return <p>Hook: {v}</p>
}

export default function App() {
  const r = useRef(null)
  const [v, setV] = useState('')
  const [show, setShow] = useState(true)

  function sub(e) {
    e.preventDefault()
    alert(r.current.value)
  }

  return (
    <>
      <form onSubmit={sub}>
        <input ref={r} onChange={e => setV(e.target.value)} />
        <button>Submit</button>
      </form>
      <button onClick={() => r.current.focus()}>Focus</button>
      <button onClick={() => setShow(!show)}>Toggle</button>
      {show && <><Old v={v} /><New v={v} /></>}
    </>
  )
}
