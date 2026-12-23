import { useEffect, useState } from 'react';

type ServerStatus = { status: string; serverId: string };

export function App() {
  const [message, setMessage] = useState('Connecting…');

  useEffect(() => {
    fetch('/api/status')
      .then((response) => {
        if (!response.ok) throw new Error(`HTTP ${response.status}`);
        return response.json() as Promise<ServerStatus>;
      })
      .then(({ serverId }) => setMessage(`Connected to ${serverId}`))
      .catch(() => setMessage('Server unavailable'));
  }, []);

  return (
    <main>
      <h1>Penalty Shootout</h1>
      <p role="status">{message}</p>
    </main>
  );
}
