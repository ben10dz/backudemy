import React from 'react';
import { getSavedTheme, setTheme } from '../../theme';
import './style.css';

export default function ThemeToggle(){
  const [theme, setT] = React.useState(getSavedTheme());
  React.useEffect(()=> setT(getSavedTheme()), []);
  return (
    <select className="theme-toggle" value={theme} onChange={e => { setTheme(e.target.value); setT(e.target.value); }}>
      <option value="auto">System</option>
      <option value="light">Light</option>
      <option value="dark">Dark</option>
    </select>
  );
}
