import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import axios from "axios";

const Login = () => {
  const [input, setInput] = useState({ email: "", password: "" });
  const navigate = useNavigate();

  const changeEventHandler = (e) => {
    setInput({ ...input, [e.target.name]: e.target.value });
  };

  const submitHandler = async (e) => {
    e.preventDefault();

    try {
      const res = await axios.post(
        "http://localhost:5000/api/v1/user/login",
        input
      );

      // ✅ SAVE DATA
      localStorage.setItem("token", res.data.token);
      localStorage.setItem("userId", res.data.user.id);

      alert("Login Success ✅");

      navigate("/");
      window.location.reload();

    } catch (error) {
      console.log(error);
      alert("Login Failed ❌");
    }
  };

  return (
    <div className="flex min-h-screen bg-gray-300 items-center justify-center">

      <form onSubmit={submitHandler} className="bg-white p-8 rounded shadow-md">

        <h2 className="text-2xl mb-4 text-center">Login</h2>

        <input
          type="email"
          name="email"
          placeholder="Email"
          value={input.email}
          onChange={changeEventHandler}
          className="border p-2 w-full mb-3"
          required
        />

        <input
          type="password"
          name="password"
          placeholder="Password"
          value={input.password}
          onChange={changeEventHandler}
          className="border p-2 w-full mb-3"
          required
        />

        <button className="bg-blue-600 text-white w-full p-2">
          Login
        </button>

      </form>
    </div>
  );
};

export default Login;