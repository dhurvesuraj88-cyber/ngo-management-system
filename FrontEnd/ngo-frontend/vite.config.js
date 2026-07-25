import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

// Backend (Spring Boot) runs on http://localhost:8080 with no CORS config.
// Rather than requiring a backend change, every request the frontend makes
// to /api/* is proxied straight through to the backend in dev mode.
export default defineConfig({
  plugins: [react()],
  server: {
    port: 5173,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
    },
  },
});
