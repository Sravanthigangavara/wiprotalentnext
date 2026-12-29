export default function StudentCard({ id, name, dept, marks }) {
  return (
    <div style={{ border: '1px solid gray', margin: 8, padding: 8 }}>
      <h3>{name}</h3>
      <p>ID: {id} | {dept} | Marks: {marks}</p>
    </div>
  )
}
