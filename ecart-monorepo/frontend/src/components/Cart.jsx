import React, { useEffect, useState } from 'react'

export default function Cart({ cartId }) {
  const [items, setItems] = useState([])
  const [total, setTotal] = useState(0)

  const refresh = () => {
    if (!cartId) return
    fetch(`/api/cart/${cartId}`).then(r=>r.json()).then(setItems)
    fetch(`/api/cart/${cartId}/total`).then(r=>r.json()).then(d=>setTotal(d.total))
  }

  useEffect(() => { refresh() }, [cartId])

  const update = async (pid, qty) => {
    await fetch(`/api/cart/${cartId}/update`, {
      method:'POST', headers:{'Content-Type':'application/json'},
      body: JSON.stringify({ productId: pid, quantity: qty })
    })
    refresh()
  }

  if (!cartId) return <p>Loading bag...</p>

  return (
    <div>
      <h2>Your Bag</h2>
      {items.length===0 ? <p>No items yet.</p> : (
        <div>
          {items.map(it => (
            <div key={it.productId} style={{display:'flex', gap:12, alignItems:'center', padding:'8px 0', borderBottom:'1px solid #eee'}}>
              <span style={{width:120}}>{it.productId}</span>
              <input type="number" min="0" value={it.quantity}
                     onChange={e=>update(it.productId, Number(e.target.value))} />
            </div>
          ))}
          <h3>Total: ₹{total.toLocaleString()}</h3>
        </div>
      )}
    </div>
  )
}
