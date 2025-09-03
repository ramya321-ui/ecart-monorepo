import React, { useEffect, useState } from 'react'

export default function Checkout({ cartId }) {
  const [total, setTotal] = useState(0)
  const [order, setOrder] = useState(null)

  useEffect(()=>{
    if (!cartId) return
    fetch(`/api/cart/${cartId}/total`).then(r=>r.json()).then(d=>setTotal(d.total))
  }, [cartId])

  const placeOrder = async () => {
    const res = await fetch(`/api/checkout/${cartId}`, { method:'POST' })
    const ord = await res.json()
    setOrder(ord)
  }

  if (!cartId) return <p>Preparing checkout...</p>

  return (
    <div>
      <h2>Checkout</h2>
      {order ? (
        <div style={{border:'1px solid #d3ffd3', background:'#f3fff3', padding:12, borderRadius:8}}>
          <h3>Order placed!</h3>
          <p>Order ID: {order.orderId}</p>
          <p>Amount: ₹{order.total.toLocaleString()}</p>
        </div>
      ) : (
        <div>
          <p>Payable amount: <strong>₹{total.toLocaleString()}</strong></p>
          <button onClick={placeOrder} disabled={total<=0}>Place Order</button>
        </div>
      )}
    </div>
  )
}
