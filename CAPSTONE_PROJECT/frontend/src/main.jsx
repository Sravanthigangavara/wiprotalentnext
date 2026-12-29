import {useEffect,useState} from 'react'
import {createRoot} from 'react-dom/client'
const api=async(u,m='GET',b)=>{const r=await fetch('/api/'+u,{method:m,headers:{'Content-Type':'application/json'},body:b&&JSON.stringify(b)});const t=await r.text();const d=t?JSON.parse(t):null;if(!r.ok)throw Error(d?.message||'Request failed');return d}
function App(){
const [u,setU]=useState(),[f,setF]=useState({}),[tab,setTab]=useState('Shop'),[ps,setPs]=useState([]),[cs,setCs]=useState([]),[q,setQ]=useState({q:'',cat:'',max:''}),[l,setL]=useState([]),[msg,setMsg]=useState(''),[m,setM]=useState('UPI')
const run=async fn=>{try{setMsg('');await fn()}catch(e){setMsg(e.message)}}
const find=()=>run(async()=>{setPs(await api('products?'+new URLSearchParams(Object.entries(q).filter(x=>x[1]))));setCs(await api('categories'))})
const nm=id=>ps.find(p=>p.id===id)?.name||'Product '+id
const open=t=>run(async()=>{setTab(t);setL([]);if(t==='Shop')return find();if(t==='Orders'){const o=await api('orders/'+u.id);setL(await Promise.all(o.map(async x=>({...x,stage:x.status==='CONFIRMED'?(await api('delivery/'+x.id)).stage:x.status}))))}else if(t==='Admin')setL(await api('inventory'));else setL(await api(t.toLowerCase()+'/'+u.id))})
useEffect(()=>{find()},[])
const inp=(k,p,t='text')=><input type={t} placeholder={p} onChange={e=>setF({...f,[k]:e.target.value})}/>
const add=(pid,wish)=>run(async()=>{await api('cart','POST',{uid:u.id,pid,qty:1,wish});setMsg(wish?'Added to wishlist':'Added to cart')})
if(!u)return <div><h1>ShopEasy</h1>{inp('name','Name (register)')}{inp('email','Email')}{inp('pass','Password','password')}<button onClick={()=>run(async()=>setU(await api('auth/login','POST',f)))}>Login</button><button onClick={()=>run(async()=>setU(await api('auth/register','POST',f)))}>Register</button><p>{msg}</p></div>
return <div><h1>ShopEasy</h1>{['Shop','Cart','Wishlist','Orders','Admin'].map(t=><button key={t} onClick={()=>open(t)}>{t}</button>)}<button onClick={()=>setU()}>Logout</button><p>{msg}</p>
{tab==='Shop'&&<><input placeholder="Search" onChange={e=>setQ({...q,q:e.target.value})}/><select onChange={e=>setQ({...q,cat:e.target.value})}><option value="">All</option>{cs.map(c=><option key={c.id}>{c.name}</option>)}</select><input type="number" placeholder="Max price" onChange={e=>setQ({...q,max:e.target.value})}/><button onClick={find}>Filter</button>
{ps.map(p=><div className="c" key={p.id}><b>{p.name}</b> ({p.cat}) ₹{p.price} <button onClick={()=>add(p.id,false)}>Add to cart</button><button onClick={()=>add(p.id,true)}>Wishlist</button><button onClick={()=>run(async()=>setMsg((await api('reviews/'+p.id)).map(r=>r.stars+'★ '+r.msg).join(' | ')||'No reviews'))}>Reviews</button><button onClick={()=>{const s=prompt('Stars 1-5'),t=s&&prompt('Review');if(s)run(async()=>{await api('reviews','POST',{pid:p.id,uid:u.id,stars:+s,msg:t});setMsg('Review saved')})}}>Rate</button></div>)}</>}
{(tab==='Cart'||tab==='Wishlist')&&l.map(i=><div className="c" key={i.id}>{nm(i.pid)} {tab==='Cart'&&'x'+i.qty} {tab==='Wishlist'&&<button onClick={()=>add(i.pid,false)}>Move to cart</button>}<button onClick={()=>run(async()=>{await api('cart/'+i.id,'DELETE');await open(tab)})}>Remove</button></div>)}
{tab==='Cart'&&<><select value={m} onChange={e=>setM(e.target.value)}><option>UPI</option><option>CARD</option><option>COD</option></select><button onClick={()=>run(async()=>{await api(`orders/${u.id}?m=${m}`,'POST');await open('Orders')})}>Pay and place order</button></>}
{tab==='Orders'&&l.map(o=><div className="c" key={o.id}>#{o.id} {o.items} ₹{o.total} <b>{o.stage}</b>{o.status==='CONFIRMED'&&o.stage!=='DELIVERED'&&<button onClick={()=>run(async()=>{await api(`delivery/${o.id}/next`,'POST');await open('Orders')})}>Next stage</button>}</div>)}
{tab==='Admin'&&<><div className="c">{inp('name','Product name')}{inp('cat','Category')}{inp('price','Price','number')}{inp('qty','Stock','number')}<button onClick={()=>run(async()=>{const p=await api('products','POST',{name:f.name,cat:f.cat,price:+f.price});await api('inventory','PUT',{pid:p.id,qty:+f.qty});if(!cs.some(c=>c.name===p.cat))await api('categories','POST',{name:p.cat});await find();await open('Admin')})}>Add product</button></div>{l.map(i=><div className="c" key={i.pid}>{nm(i.pid)}: {i.qty} in stock</div>)}</>}
</div>}
createRoot(document.getElementById('root')).render(<App/>)
