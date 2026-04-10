import { useEffect, useState } from "react";
import axios from "axios";

function Profile() {

  const [user, setUser] = useState({});

  useEffect(() => {

    const id = localStorage.getItem("userId");

    if(!id){
      window.location = "/login";
    }

    axios.get(`http://localhost:9092/user/${id}`)
      .then(res => setUser(res.data))
      .catch(() => alert("Error"));

  }, []);

  return (
    <div>
      <h2>Profile</h2>

      <p>Username: {user.username}</p>
      <p>Email: {user.email}</p>

      <br/>

      <a href="/home">Back to Home</a>
    </div>
  );
}

export default Profile;