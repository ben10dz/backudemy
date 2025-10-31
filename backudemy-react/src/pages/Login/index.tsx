import React,{useState} from 'react';
import { useNavigate, useLocation } from 'react-router-dom';
import './style.css';
import AuthService from '../../services/auth-service';

export default function Login(){
  const authService = AuthService;
  const navigate = useNavigate();
  const location = useLocation();
  const from = (location.state as any)?.from?.pathname || '/';

  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState<string | null>(null);

  const login = async (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    setError(null);
    const { access_token, refresh_token } = await authService.login(email, password);
    if (access_token) {
      navigate(from, { replace: true });
    } else {
      setError('Invalid email or password');
    }
  }

  return (
    <div className="auth-page">
      <div className="auth-card">
        {error && <div className="error">{error}</div>}
        <h2>Login</h2>
        <form method='post' onSubmit={login}>
          <label>Email<input type="email" name="email" value={email} onChange={(e) => setEmail(e.target.value)} /></label>
          <label>Password<input type="password" name="password" value={password} onChange={(e) => setPassword(e.target.value)} /></label>
          <button type="submit" className="btn primary">Login</button>
        </form>
      </div>
    </div>
  )
}
