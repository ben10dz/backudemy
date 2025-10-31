import React from "react";
import "./style.css";
import SignUphero from "@assets/signup-hero.jpg";
export default function Signup() {
  const register = () => {
    // Handle registration logic here
  };
  return (
    <div className="auth-page">
      <div className="auth-layout">
        <div className="hero-image-container">
          <img src={SignUphero} alt="Signup Hero" />
        </div>
        <div className="auth-card">
          <h2>Sign up with email</h2>
          <form onSubmit={register}>
            <label>
              Full name
              <input type="text" name="name" />
            </label>
            <label>
              Email
              <input type="email" name="email" />
            </label>
            <div className="condition-container">
              <input type="checkbox" name="checkbox" />
              <label>
                I agree to the terms and conditions <a href="#">here</a>
              </label>
            </div>
            <button type="submit" className="btn primary">
              Continue
            </button>
          </form>
        </div>
      </div>
    </div>
  );
}
