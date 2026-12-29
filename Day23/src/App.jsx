import { BrowserRouter, Routes, Route, Link } from 'react-router-dom'
import Students from './Students.jsx'
import List from './List.jsx'

export default function App() {
  return (
    <BrowserRouter>
      <nav><Link to="/">Students</Link> | <Link to="/courses">Courses</Link> | <Link to="/marks">Marks</Link></nav>
      <Routes>
        <Route path="/" element={<Students />} />
        <Route path="/courses" element={<List key="c" u="/api/courses" />} />
        <Route path="/marks" element={<List key="m" u="/api/marks" />} />
      </Routes>
    </BrowserRouter>
  )
}
