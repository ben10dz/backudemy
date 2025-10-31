import { api, setAuthTokens, clearAuthTokens } from './api';

class AuthService {
    async login(email: string, password: string): Promise<any | null> {
        try {
            const response = await api.post('/api/auth/login', { email, password });
            const access_token = response?.data?.accessToken as string | undefined;
            const refresh_token = response?.data?.refreshToken as string | undefined;
            if (access_token) {
                setAuthTokens(access_token, refresh_token);
                return { access_token, refresh_token };
            }
            return null;
        } catch (error) {
            console.error('Login failed:', error);
            return null;
        }
    }
    
    async sendEmailVerificationCode(email: string): Promise<boolean> {
        try {
            await api.post('/api/auth/send-verification-code', { email });
            return true;
        } catch (error) {
            console.error('Sending verification code failed:', error);
            return false;
        }
    }

    async signup(name: string, email: string, password: string): Promise<any | null> {
        try {
            const response = await api.post('/api/auth/signup', { name, email, password });
            return response.data;
        } catch (error) {
            console.error('Signup failed:', error);
            return null;
        }
    }

    logout() {
        clearAuthTokens();
    }
}

export default new AuthService();