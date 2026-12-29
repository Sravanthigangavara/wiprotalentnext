import { BrowserRouter, Routes, Route, Link, Outlet, useParams, useNavigate } from 'react-router-dom'

const a = [{ id: 1, name: 'Ravi' }, { id: 2, name: 'Sita' }]

function Students() {
  return (
    <>
      {a.map(s => <p key={s.id}><Link to={'' + s.id}>{s.name}</Link></p>)}
      <Outlet />
    </>
  )
}

function Detail() {
  const { id } = useParams()
  const go = useNavigate()
  const s = a.find(x => x.id === Number(id))
  return (
    <>
      <h3>{s ? s.id + ': ' + s.name : 'Not found'}</h3>
      <button onClick={() => go('/students')}>Back</button>
    </>
  )
}

export default function App() {
  return (
    <BrowserRouter>
      <Link to="/">Home</Link> | <Link to="/students">Students</Link>
      <Routes>
        <Route path="/" element={<h2>Home</h2>} />
        <Route path="/students" element={<Students />}>
          <Route path=":id" element={<Detail />} />
        </Route>
      </Routes>
    </BrowserRouter>
  )
}
