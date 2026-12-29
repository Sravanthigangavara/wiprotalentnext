import { Header, Footer, StudentList, StudentDetails } from './Parts.jsx'
import a from './data.js'

export default function App() {
  return (
    <>
      <Header />
      <StudentList a={a} />
      <StudentDetails s={a[0]} />
      <Footer />
    </>
  )
}
