import { cleanup, render, screen } from '@testing-library/react';
import { afterEach, expect, test, vi } from 'vitest';
import { App } from './App';

afterEach(() => {
  cleanup();
  vi.unstubAllGlobals();
});

test('shows which server answered', async () => {
  vi.stubGlobal(
    'fetch',
    vi.fn().mockResolvedValue(Response.json({ status: 'ok', serverId: 'server-a' })),
  );

  render(<App />);

  expect(await screen.findByText('Connected to server-a')).toBeTruthy();
});

test('says so when the server is down', async () => {
  vi.stubGlobal('fetch', vi.fn().mockRejectedValue(new Error('offline')));

  render(<App />);

  expect(await screen.findByText('Server unavailable')).toBeTruthy();
});
