import { useState } from "react";
import axios from "axios";

function App(){
 const [role,setRole]=useState("");
 const [products,setProducts]=useState([]);

 const login=async()=>{
  const res=await axios.post("http://localhost:8080/auth/login",
  {username:"admin",password:"123"});
  setRole(res.data);
 };

 const load=async()=>{
  const res=await axios.get("http://localhost:8080/products");
  setProducts(res.data);
 };

 return(
  <div>
   <h2>Login</h2>
   <button onClick={login}>Login</button>

   <h2>Products</h2>
   <button onClick={load}>Load</button>

   {products.map(p=>(<div key={p.id}>{p.name}-{p.price}</div>))}

   {role==="ROLE_ADMIN" && <h3>Admin Access</h3>}
  </div>
 );
}

export default App;
