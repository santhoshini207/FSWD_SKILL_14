import { useState } from "react";
import axios from "axios";
import { useNavigate, Link } from "react-router-dom";

function Register() {

  const [user, setUser] = useState({
    username: "",
    email: "",
    password: ""
  });

  const navigate = useNavigate();

  const handleChange = (e) => {
    setUser({
      ...user,
      [e.target.name]: e.target.value
    });
  };

  const register = async () => {
    try {
      await axios.post("http://localhost:9092/register", user);
      alert("Registered Successfully");

      navigate("/login");   // ✅ IMPORTANT
    } catch (err) {
      alert("Registration Failed");
      console.log(err);
    }
  };

  return (
    <div>
      <h2>Register</h2>

      <input
        name="username"
        placeholder="Username"
        onChange={handleChange}
      />

      <br /><br />

      <input
        name="email"
        placeholder="Email"
        onChange={handleChange}
      />

      <br /><br />

      <input
        type="password"
        name="password"
        placeholder="Password"
        onChange={handleChange}
      />

      <br /><br />

      <button onClick={register}>Register</button>

      <br /><br />

      <Link to="/login">Go to Login</Link>
    </div>
  );
}

export default Register;