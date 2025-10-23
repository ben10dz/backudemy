import React from 'react';
import './style.css';

export default function Signup(){
  return (
    <div className="auth-page">
      <div className="auth-card">
        <h2>Sign up</h2>
        <form>
          <label>Name<input type="text" name="name" /></label>
          <label>Email<input type="email" name="email" /></label>
          <label>Password<input type="password" name="password" /></label>
          <button type="submit" className="btn primary">Create account</button>
        </form>
      </div>
    </div>
  )
}
