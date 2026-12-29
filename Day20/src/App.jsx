import { BrowserRouter, Routes, Route, Link, Navigate } from 'react-router-dom'
import { Auth, useAuth } from './Auth.jsx'

const Page = ({ t }) => <h2>{t}</h2>

function Login() {
  const { u, setU } = useAuth()
  return u
    ? <button onClick={() => setU(null)}>Logout {u}</button>
    : <button onClick={() => setU('Student')}>Login</button>
}

function Guard({ children }) {
  const { u } = useAuth()
  return u ? children : <Navigate to="/" />
}

export default function App() {
  return (
    <Auth>
      <BrowserRouter>
        <nav>
          <Link to="/">Home</Link> | <Link to="/student">Student</Link> | <Link to="/courses">Courses</Link> | <Link to="/about">About</Link> <Login />
        </nav>
        <Routes>
          <Route path="/" element={<Page t="Home" />} />
          <Route path="/student" element={<Guard><Page t="Student Dashboard" /></Guard>} />
          <Route path="/courses" element={<Page t="Courses" />} />
          <Route path="/about" element={<Page t="About" />} />
        </Routes>
      </BrowserRouter>
    </Auth>
  )
}
