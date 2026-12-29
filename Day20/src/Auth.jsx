import { createContext, useContext, useState } from 'react'

const C = createContext()

export function Auth({ children }) {
  const [u, setU] = useState(null)
  return <C.Provider value={{ u, setU }}>{children}</C.Provider>
}

export const useAuth = () => useContext(C)
