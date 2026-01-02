import React, { useState } from "react";
import Login from "./pages/Login";
import Register from "./pages/Register";
import Notes from "./pages/Notes";

function App() {
  const [token, setToken] = useState(localStorage.getItem("token"));

  const logout = () => {
    localStorage.removeItem("token");
    setToken(null);
  };

  if (!token) {
    return (
      <>
        <Register />
        <Login setToken={setToken} />
      </>
    );
  }

  return (
    <>
      <button onClick={logout}>Logout</button>
      <Notes />
    </>
  );
}

export default App;
