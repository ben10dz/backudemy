import React from 'react';
import './style.css';

const services = [
  {title:'Business', desc:'Courses to grow your business skills'},
  {title:'Development', desc:'Web, mobile and backend development'},
  {title:'Design', desc:'UI, UX and product design'},
]

export default function Services(){
  return (
    <section id="services" className="services">
      <div className="container">
        <h2>Popular categories</h2>
        <div className="services-grid">
          {services.map(s=> (
            <div className="service-card" key={s.title}>
              <h3>{s.title}</h3>
              <p>{s.desc}</p>
            </div>
          ))}
        </div>
      </div>
    </section>
  )
}
