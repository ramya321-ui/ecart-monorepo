import React, { useEffect, useState } from 'react'
import { Routes, Route, Link, useNavigate } from 'react-router-dom'
import ProductList from '../components/ProductList'
import Cart from '../components/Cart'
import Checkout from '../components/Checkout'

const api = (path, opts) => fetch(import.meta.env.VITE_API_BASE || path, opts)

export default function App() {
  const [cartId, setCartId] = useState(localStorage.getItem('cartId'))

  useEffect(() => {
    if (!cartId) {
      fetch('/api/cart/ensure', { method: 'POST', headers: {'Content-Type':'application/json'}, body: '{}' })
        .then(r => r.json()).then(d => {
          localStorage.setItem('cartId', d.cartId)
          setCartId(d.cartId)
        })
    }
  }, [])

  return (
    <div style={{fontFamily:'system-ui, Arial', maxWidth:960, margin:'0 auto', padding:16}}>
      <header style={{display:'flex', justifyContent:'space-between', alignItems:'center'}}>
        <Link to="/" style={{textDecoration:'none'}}><h1>E‑cart</h1></Link>
        <nav style={{display:'flex', gap:16}}>
          <Link to="/">Products</Link>
          <Link to="/cart">Bag</Link>
          <Link to="/checkout">Checkout</Link>
        </nav>
      </header>
      <Routes>
        <Route path="/" element={<ProductList cartId={cartId} />} />
        <Route path="/cart" element={<Cart cartId={cartId} />} />
        <Route path="/checkout" element={<Checkout cartId={cartId} />} />
      </Routes>
      <footer style={{marginTop:24, fontSize:12, opacity:0.7}}>
        Demo only — in‑memory backend, no persistence.
      </footer>
    </div>
  )
}
