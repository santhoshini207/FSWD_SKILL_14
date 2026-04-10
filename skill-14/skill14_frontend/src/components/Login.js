import { useState } from "react";
import axios from "axios";
import { useNavigate, Link } from "react-router-dom";

function Login() {

  const [user, setUser] = useState({
    username: "",
    password: ""
  });

  const navigate = useNavigate();

  const login = async () => {
    try {
      const res = await axios.post("http://localhost:9092/login", user);

      localStorage.setItem("userId", res.data.id);
      alert("Login Success");

      navigate("/home");   // ✅ FIXED
    } catch {
      alert("Invalid Credentials");
    }
  };

  return (
    <div>
      <h2>Login</h2>

      <input placeholder="Username"
        onChange={e => setUser({ ...user, username: e.target.value })} />

      <br /><br />

      <input placeholder="Password"
        type="password"
        onChange={e => setUser({ ...user, password: e.target.value })} />

      <br /><br />

      <button onClick={login}>Login</button>

      <br /><br />

      <Link to="/register">Go to Register</Link>
    </div>
  );
}

export default Login;