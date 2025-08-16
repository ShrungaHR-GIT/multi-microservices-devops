import React, {useEffect, useState} from 'react'
import {createRoot} from 'react-dom/client'
import axios from 'axios'
const API_USERS = import.meta.env.VITE_USERS_API || '/users/api/users'
const API_TODOS = import.meta.env.VITE_TODOS_API || '/todos/api/todos'
function App(){
  const [users, setUsers] = useState([]); const [todos,setTodos]=useState([])
  useEffect(()=>{ axios.get(API_USERS).then(r=>setUsers(r.data)).catch(()=>{}); axios.get(API_TODOS).then(r=>setTodos(r.data)).catch(()=>{}) },[])
  return (<div style={{fontFamily:'sans-serif',margin:40}}><h3>Microservices Demo</h3>
    <div style={{display:'flex',gap:20}}>
      <div><h4>Users</h4><ul>{users.map(u=>(<li key={u.id}>{u.name} ({u.email})</li>))}</ul></div>
      <div><h4>Todos</h4><ul>{todos.map(t=>(<li key={t.id}>{t.title}</li>))}</ul></div>
    </div></div>)
}
createRoot(document.getElementById('root')).render(<App/>)