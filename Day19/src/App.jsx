import { useEffect, useState } from 'react'

function withLogger(C) {
  return function Logged(p) {
    useEffect(() => console.log(C.name + ' rendered', p))
    return <C {...p} />
  }
}

const StudentList = ({ a }) => <ul>{a.map(x => <li key={x}>{x}</li>)}</ul>
const CourseList = ({ a }) => <ol>{a.map(x => <li key={x}>{x}</li>)}</ol>
const S = withLogger(StudentList)
const C = withLogger(CourseList)

function Counter({ render }) {
  const [n, setN] = useState(0)
  return render(n, () => setN(n + 1))
}

export default function App() {
  return (
    <>
      <h2>Students</h2>
      <S a={['Ravi', 'Sita']} />
      <h2>Courses</h2>
      <C a={['Java', 'React']} />
      <Counter render={(n, f) => <button onClick={f}>Clicked {n}</button>} />
    </>
  )
}
