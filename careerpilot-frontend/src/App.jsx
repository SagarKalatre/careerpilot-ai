
import { useEffect, useState } from 'react';
import api from './services/api';

function App() {
  const [backendStatus, setBackendStatus] = useState('Checking...');
  const [message, setMessage] = useState('');

  useEffect(() => {
    api.get('/health')
      .then((response) => {
        setBackendStatus(response.data.status);
        setMessage(response.data.message);
      })
      .catch((error) => {
        console.error('Backend connection failed:', error);
        setBackendStatus('Connection Failed');
        setMessage('Unable to connect to CareerPilot AI backend.');
      });
  }, []);

  return (
    <div className="container py-5">
      <div className="card shadow-sm mx-auto" style={{ maxWidth: '650px' }}>
        <div className="card-body p-4 text-center">
          <h1 className="mb-3">CareerPilot AI</h1>

          <p className="text-muted">
            Intelligent Job & Resume Assistant
          </p>

          <hr />

          <h4>Backend Connection</h4>

          <h5 className={
            backendStatus === 'UP'
              ? 'text-success'
              : backendStatus === 'Checking...'
                ? 'text-warning'
                : 'text-danger'
          }>
            {backendStatus}
          </h5>

          <p>{message}</p>
        </div>
      </div>
    </div>
  );
}

export default App;
