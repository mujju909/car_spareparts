// import { useState } from 'react'
// import reactLogo from './assets/react.svg'
// import viteLogo from '/vite.svg'
// import './App.css'
// import Login from './Components/Login'
// import Signup from './Components/Signup'
// import Timepass from './Components/Home'
// import { createBrowserRouter, Outlet, RouterProvider } from'react-router-dom'
// import ForgotPassword from './Components/ForgotPassword '
// import ResetPassword from './Components/ResetPassword '
// import Footer from './Components/Footer'
// import Services from './Components/Services'
// import About from './Components/About'
// import Navbar from './Components/Navbar'
// import CreateProductPage from './Components/CreateProductPage'
// import ProductDetails from './Components/ProductDetails'
// import CategoryPage from './Components/CategoryPage'
// import DashBoard from './Components/DashBoard'
// import UpdateProductPage from './Components/UpdateProductPage'
// import Home from './Components/Home'
// import DeleteProductPage from './Components/DeleteProductPage'
// import Cart from './Components/Cart'
// // import ManageProducts from './Components/ManageProducts'
// // import OrderHistory from './Components/OrderHistory'
// // import ManageCategories from './Components/ManageCategories'

// const Layout = () => {
//   return (
//     <>
//       <Navbar />
//       <main className="min-h-screen">
//         <Outlet /> {/* Placeholder for nested routes */}
//       </main>
//       <Footer />
//     </>
//   );
// };

// const appRouter = createBrowserRouter([
//   {
//     path: '/',
//     element: <Layout />,
//     children: [
//       {
//         path: '/',
//         element: <Home />,
//       },
//       {
//         path: 'login',
//         element: <Login />,
//       },
//       {
//         path: 'signup',
//         element: <Signup />,
//       },
//       {
//         path: 'forgot-password',
//         element: <ForgotPassword />,
//       },
//       {
//         path: 'reset-password/:token',
//         element: <ResetPassword />,
//       },
//       {
//         path: 'services',
//         element: <Services />,
//       },
//       {
//         path: 'about',
//         element: <About />,
//       },
//       {
//         path: 'create-product',
//         element: <CreateProductPage />,
//       },
//       {
//         path: '/product/:id',
//         element: <ProductDetails />,
//       },
//       {
//         path: '/category/:category',
//         element: <CategoryPage />,
//       },
//       {
//         path: '/dashboard',
//         element: <DashBoard />,
//       },
//       {
//         path: '/update-product/:productId',
//         element: <UpdateProductPage />,
//       },
//       {
//         path: '/delete-product/:productId',
//         element: <DeleteProductPage />,
//       },
//       {
//         path: '/cart',
//         element: <Cart />,
//       },
//       // {
//       //   path: '/manage-products',
//       //   element: <ManageProducts />,
//       // },
//       // {
//       //   path: '/orders',
//       //   element: <OrderHistory />,
//       // },
//       // {
//       //   path: '/categories',
//       //   element: <ManageCategories />,
//       // },
//     ],
//   },
// ]);

// function App() {
//   return <RouterProvider router={appRouter} />;
// }

// export default App;
import './App.css'
import { createBrowserRouter, Outlet, RouterProvider } from 'react-router-dom'

import Navbar from './Components/Navbar'
import Footer from './Components/Footer'

import Login from './Components/Login'
import Signup from './Components/Signup'
import Home from './Components/Home'
import ForgotPassword from './Components/ForgotPassword'
import ResetPassword from './Components/ResetPassword'
import Services from './Components/Services'
import About from './Components/About'
import CreateProductPage from './Components/CreateProductPage'
import ProductDetails from './Components/ProductDetails'
import CategoryPage from './Components/CategoryPage'
import DashBoard from './Components/DashBoard'
import UpdateProductPage from './Components/UpdateProductPage'
import DeleteProductPage from './Components/DeleteProductPage'
import Cart from './Components/Cart'
// import OrderHistory from './Components/OrderHistory';
import OrderHistory from "./Components/OrderHistory";

const Layout = () => {
  return (
    <>
      <Navbar />
      <main className="min-h-screen">
        <Outlet />
      </main>
      <Footer />
    </>
  );
};

const appRouter = createBrowserRouter([
  {
    path: '/',
    element: <Layout />,
    children: [

      // ✅ Home (Product list should be here)
      {
        path: '/',
        element: <Home />,
      },

      // Auth
      { path: 'login', element: <Login /> },
      { path: 'signup', element: <Signup /> },
      { path: 'forgot-password', element: <ForgotPassword /> },
      { path: 'reset-password/:token', element: <ResetPassword /> },

      // Pages
      { path: 'services', element: <Services /> },
      { path: 'about', element: <About /> },

      // Product CRUD
      { path: 'create-product', element: <CreateProductPage /> },
      { path: 'product/:id', element: <ProductDetails /> },
      { path: 'update-product/:productId', element: <UpdateProductPage /> },
      { path: 'delete-product/:productId', element: <DeleteProductPage /> },

      // Category & Dashboard
      { path: 'category/:category', element: <CategoryPage /> },
      { path: 'dashboard', element: <DashBoard /> },

      // Cart
      { path: 'cart', element: <Cart /> },

      // { path: 'orders', element: <OrderHistory /> },
      { path: "orders", element: <OrderHistory /> },
    ],
  },
]);

function App() {
  return <RouterProvider router={appRouter} />;
}

export default App;