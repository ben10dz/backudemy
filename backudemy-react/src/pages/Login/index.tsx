import React from 'react';
import './style.css';

export default function Login(){
  return (
    <div className="auth-page">
      <div className="auth-card">
        <h2>Login</h2>
        <form>
          <label>Email<input type="email" name="email" /></label>
          <label>Password<input type="password" name="password" /></label>
          <button type="submit" className="btn primary">Login</button>
        </form>
      </div>
    </div>
  )
}
