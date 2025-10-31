import './style.css';
import Logo from '../Logo';
import Searchbar from '../Searchbar';
import ThemeToggle from '../ThemeToggle';

export default function Header() {
  return (
    <header className="site-header">
      <div className="container header-inner">
        <div className="logo-wrap">
          <a href="/">
            <Logo />
          </a>
        </div>
        <div className="search-wrap">
          <Searchbar />
        </div>
        <nav className="nav">
          <ul>
            <li><a href="#about">About</a></li>
            <li><a href="#services">Services</a></li>
            <li><a href="#features">Features</a></li>
            
            <li><a className="btn" href="/login">Login</a></li>
            <li><a className="btn primary" href="/signup">Sign up</a></li>
            <li><ThemeToggle /></li>
          </ul>
        </nav>
      </div>
    </header>
  );
}
