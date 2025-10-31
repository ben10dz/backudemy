const ACCESS_KEY = 'access_token';
const REFRESH_KEY = 'refresh_token';

export function setStoredTokens(access?: string | null, refresh?: string | null) {
  try {
    if (access == null) {
      localStorage.removeItem(ACCESS_KEY);
    } else {
      localStorage.setItem(ACCESS_KEY, access);
    }
    if (refresh == null) {
      localStorage.removeItem(REFRESH_KEY);
    } else {
      localStorage.setItem(REFRESH_KEY, refresh);
    }
  } catch {
    console.error('Failed to store tokens in localStorage');
  }
}

export function getStoredAccessToken(): string | null {
  try {
    return localStorage.getItem(ACCESS_KEY);
  } catch {
    return null;
  }
}

export function getStoredRefreshToken(): string | null {
  try {
    return localStorage.getItem(REFRESH_KEY);
  } catch {
    return null;
  }
}

export function clearStoredTokens() {
  try {
    localStorage.removeItem(ACCESS_KEY);
    localStorage.removeItem(REFRESH_KEY);
  } catch {}
}
