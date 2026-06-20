import React, { useEffect, useState } from "react";
import axios from "axios";

const OrderHistory = () => {

  const [orders, setOrders] = useState([]);

  const userId = localStorage.getItem("userId");

  const loadOrders = async () => {
    try {
      const res = await axios.get(`http://localhost:5000/api/v1/order/${userId}`);
      setOrders(res.data);
    } catch (err) {
      console.log(err);
    }
  };

  useEffect(() => {
    if (userId) {
      loadOrders();
    }
  }, [userId]);

  return (
    <div className="p-6 bg-gray-300 min-h-screen">

      <h1 className="text-3xl text-center mb-8">
        Order History
      </h1>

      {orders.length > 0 ? (

        <div className="grid grid-cols-1 md:grid-cols-2 gap-6">

          {orders.map((o) => (

            <div key={o.id} className="bg-gray-800 text-white p-4 rounded">

              <h2 className="text-xl font-bold">
                Order ID: {o.id}
              </h2>

              <p>Date: {o.orderDate}</p>

              <p>
                Status:
                <span className="ml-2 font-bold text-yellow-400">
                  {o.status}
                </span>
              </p>

              <p className="text-green-400 font-bold mt-2">
                Total: ₹{o.totalPrice}
              </p>

            </div>

          ))}

        </div>

      ) : (
        <p className="text-center">No orders found</p>
      )}

    </div>
  );
};

export default OrderHistory;