import React from 'react';
import './style.css';

export default function Hero(){
  return (
    <section className="hero">
      <div className="container hero-inner">
        <div className="hero-copy">
          <h1>Learn the skills to advance your career</h1>
          <p>Master in-demand topics from industry experts — real projects, certificates, and more.</p>
          <div className="hero-cta">
            <a className="btn primary" href="#services">Browse Courses</a>
            <a className="btn" href="#features">Why Backademy</a>
          </div>
        </div>
        <div className="hero-media">
          <div className="hero-card">Promotional image / video placeholder</div>
        </div>
      </div>
    </section>
  )
}
