import axios from 'axios';
import type { AxiosError, AxiosInstance } from 'axios';
import { getStoredAccessToken, setStoredTokens, clearStoredTokens, getStoredRefreshToken } from '../utils/token';

// Base URL for the backend API (default to localhost:8080)
const BASE_URL = (import.meta.env.VITE_API_URL as string) || 'http://localhost:8080';

// Plain axios instance (no auth header) - use for public endpoints like login/register
export const api: AxiosInstance = axios.create({
  baseURL: BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Authenticated axios instance - Authorization header will be added when token is set
export const authApi: AxiosInstance = axios.create({
  baseURL: BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});


function applyAccessTokenHeader(token?: string | null) {
  if (token) {
    authApi.defaults.headers.common['Authorization'] = `Bearer ${token}`;
  } else {
    delete authApi.defaults.headers.common['Authorization'];
  }
}

export function setAuthTokens(access?: string | null, refresh?: string | null) {
  setStoredTokens(access ?? null, refresh ?? null);
  applyAccessTokenHeader(access ?? null);
}

export function clearAuthTokens() {
  clearStoredTokens();
  applyAccessTokenHeader(null);
}


const existing = getStoredAccessToken();
if (existing) applyAccessTokenHeader(existing);

// --- Refresh logic variables ---
let isRefreshing = false;
let failedQueue: {
  resolve: (value?: unknown) => void;
  reject: (error: unknown) => void;
}[] = [];

const processQueue = (error: unknown, token: string | null = null) => {
  failedQueue.forEach((p) => {
    if (error) p.reject(error);
    else p.resolve(token);
  });
  failedQueue = [];
};

authApi.interceptors.response.use(
  (res) => res,
  async (error: AxiosError) => {
    const originalRequest: any = error.config;
    if (error.response?.status === 401 && !originalRequest._retry) {
      const refreshToken = getStoredRefreshToken();
      if (!refreshToken) {
        clearAuthTokens();
        return Promise.reject(error);
      }

      if (isRefreshing) {
        // Wait until the refresh is done, then retry
        return new Promise((resolve, reject) => {
          failedQueue.push({ resolve, reject });
        })
          .then((token) => {
            if (token && typeof token === 'string') {
              originalRequest.headers['Authorization'] = `Bearer ${token}`;
            }
            return authApi(originalRequest);
          })
          .catch((err) => Promise.reject(err));
      }

      originalRequest._retry = true;
      isRefreshing = true;

      try {
        const response = await api.post('/auth/refresh', { refresh: refreshToken });
        const newAccessToken = response.data?.access_token;
        const newRefreshToken = response.data?.refresh_token ?? refreshToken;

        setAuthTokens(newAccessToken, newRefreshToken);
        processQueue(null, newAccessToken);

        originalRequest.headers['Authorization'] = `Bearer ${newAccessToken}`;
        return authApi(originalRequest);
      } catch (refreshErr) {
        processQueue(refreshErr, null);
        clearAuthTokens();
        return Promise.reject(refreshErr);
      } finally {
        isRefreshing = false;
      }
    }

    return Promise.reject(error);
  }
);

export default api;
