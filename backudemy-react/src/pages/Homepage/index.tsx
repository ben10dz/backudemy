import './style.css';
import { Header, Hero, About, Services, Features } from '../../components';

export default function Homepage() {
  return (
    <div className="page">
      <Header />
      <main className="page-content">
        <Hero />
        <About />
        <Services />
        <Features />
      </main>
    </div>
  );
}
