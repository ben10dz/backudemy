const THEME_KEY = 'theme-preference'; // 'auto' | 'light' | 'dark'

export function applyTheme(theme: string) {
  const root = document.documentElement;
  if (theme === 'auto') {
    root.removeAttribute('data-theme');
  } else {
    root.setAttribute('data-theme', theme);
  }
}

export function getSavedTheme() {
  return localStorage.getItem(THEME_KEY) || 'auto';
}

export function initTheme() {
  const saved = getSavedTheme();
  applyTheme(saved);

  const mq = window.matchMedia('(prefers-color-scheme: dark)');
  mq.addEventListener?.('change', () => {
    if (getSavedTheme() === 'auto') {
      applyTheme('auto');
    }
  });
}

export function setTheme(theme: string) {
  localStorage.setItem(THEME_KEY, theme);
  applyTheme(theme);
}
