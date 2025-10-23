import React from 'react';
import './style.css';

const features = [
  'Project-based learning',
  'Expert instructors',
  'Certificates of completion',
  'Lifetime access',
]

export default function Features(){
  return (
    <section id="features" className="features">
      <div className="container">
        <h2>Why learn with Backademy</h2>
        <ul className="features-list">
          {features.map(f=> <li key={f}>{f}</li>)}
        </ul>
      </div>
    </section>
  )
}
