import react from '@vitejs/plugin-react';
import { defineConfig } from 'vitest/config';

export default defineConfig({
  plugins: [react()],
  server: {
    // `npm run dev` sends API calls to the backend, as Nginx does in Docker.
    proxy: { '/api': 'http://localhost:8080' },
  },
  test: { environment: 'jsdom' },
});
