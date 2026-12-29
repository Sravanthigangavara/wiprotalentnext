import StudentCard from './StudentCard.jsx'

export const Header = () => <h1>Student Management</h1>

export const Footer = () => <footer>Wipro TalentNext</footer>

export const StudentList = ({ a }) => a.map(s => <StudentCard key={s.id} {...s} />)

export const StudentDetails = ({ s }) => (
  <>
    <h2>Details</h2>
    <p>{s.name}, {s.dept}, {s.marks}</p>
  </>
)
