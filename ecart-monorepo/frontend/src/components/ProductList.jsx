import React, { useEffect, useState } from 'react'

export default function ProductList({ cartId }) {
  const [products, setProducts] = useState([])
  const [adding, setAdding] = useState(null)

  useEffect(() => {
    fetch('/api/products').then(r => r.json()).then(setProducts)
  }, [])

  const add = async (pid) => {
    if (!cartId) return
    setAdding(pid)
    await fetch(`/api/cart/${cartId}/add`, {
      method:'POST',
      headers:{'Content-Type':'application/json'},
      body: JSON.stringify({ productId: pid, quantity: 1 })
    })
    setAdding(null)
    alert('Added to bag')
  }

  return (
    <div style={{display:'grid', gridTemplateColumns:'repeat(auto-fill,minmax(220px,1fr))', gap:16}}>
      {products.map(p => (
        <div key={p.id} style={{border:'1px solid #eee', borderRadius:12, padding:12}}>
          <img src={p.imageUrl} alt={p.name} style={{width:'100%', height:160, objectFit:'contain'}} />
          <h3 style={{margin:'8px 0'}}>{p.name}</h3>
          <p style={{fontSize:12, opacity:0.8}}>{p.description}</p>
          <div style={{display:'flex', justifyContent:'space-between', alignItems:'center', marginTop:8}}>
            <strong>₹{p.price.toLocaleString()}</strong>
            <button disabled={!cartId || adding===p.id} onClick={()=>add(p.id)}>
              {adding===p.id ? 'Adding...' : 'Add to Bag'}
            </button>
          </div>
        </div>
      ))}
    </div>
  )
}
