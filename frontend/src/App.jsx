import { useCallback, useEffect, useState } from 'react';

const resources = [
  { key: 'patients', label: 'Patients', endpoint: '/api/patients' },
  { key: 'doctors', label: 'Doctors', endpoint: '/api/doctors' },
  { key: 'appointments', label: 'Appointments', endpoint: '/api/appointments' },
];

export default function App() {
  const [data, setData] = useState({});
  const [status, setStatus] = useState('Connecting…');
  const [error, setError] = useState('');

  const loadData = useCallback(async () => {
    setStatus('Connecting…');
    setError('');
    try {
      const results = await Promise.all(
        resources.map(async ({ key, endpoint }) => {
          const response = await fetch(endpoint);
          if (!response.ok) throw new Error(`${endpoint} returned ${response.status}`);
          return [key, await response.json()];
        }),
      );
      setData(Object.fromEntries(results));
      setStatus('Connected');
    } catch (err) {
      setStatus('Disconnected');
      setError('Could not reach the backend. Make sure the Spring Boot API is running on port 8080.');
    }
  }, []);

  useEffect(() => { loadData(); }, [loadData]);

  return (
    <main className="page">
      <header className="topbar">
        <div className="brand-mark" aria-hidden="true">+</div>
        <div>
          <p className="eyebrow">HOSPITAL MANAGEMENT SYSTEM</p>
          <h1>Backend connection</h1>
        </div>
      </header>

      <section className="connection-card" aria-live="polite">
        <div className={`status-dot ${status === 'Connected' ? 'online' : status === 'Disconnected' ? 'offline' : ''}`} />
        <div className="connection-copy">
          <strong>{status}</strong>
          <span>{status === 'Connected' ? 'The frontend can read data from the hospital API.' : 'Checking the hospital API at localhost:8080.'}</span>
        </div>
        <button className="refresh-button" onClick={loadData} type="button">Refresh</button>
      </section>

      {error && <p className="error-message" role="alert">{error}</p>}

      <section className="resource-grid" aria-label="Backend data">
        {resources.map(({ key, label }) => (
          <article className="resource-card" key={key}>
            <span className="resource-label">{label}</span>
            <strong className="resource-count">{Array.isArray(data[key]) ? data[key].length : '—'}</strong>
            <span className="resource-caption">records returned by API</span>
          </article>
        ))}
      </section>

      <footer>React frontend <span>·</span> Spring Boot REST API</footer>
    </main>
  );
}
