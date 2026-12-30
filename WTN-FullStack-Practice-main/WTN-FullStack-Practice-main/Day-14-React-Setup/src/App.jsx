import React from 'react';
import Welcome from './components/Welcome.jsx';

export default function App() {
  const student = {
    studentId: 1,
    studentName: 'Raghavendra',
    department: 'CSE',
    email: 'raghavendra@example.edu',
    marks: 92,
  };

  return (
    <div className="page">
      <div className="topbar">
        <div>
          <h1>Day-14: Introduction to React &amp; Project Setup</h1>
          <div className="muted">Vite + React 18 | Welcome Component &amp; Project Structure</div>
        </div>
        <span className="badge">React 18 + Vite</span>
      </div>

      <Welcome student={student} />

      <div className="card" style={{ marginTop: 16 }}>
        <h3 style={{ margin: '0 0 10px', color: '#38bdf8' }}>Vite React Project Structure</h3>
        <table>
          <thead><tr><th>File / Folder</th><th>Purpose</th></tr></thead>
          <tbody>
            <tr><td><code>package.json</code></td><td>Dependencies, scripts (<code>dev</code>, <code>build</code>), and project metadata</td></tr>
            <tr><td><code>src/</code></td><td>Application source code (components, styles, data, hooks)</td></tr>
            <tr><td><code>public/</code></td><td>Static assets served directly without bundling</td></tr>
            <tr><td><code>src/App.jsx</code></td><td>Root UI component composing the application layout</td></tr>
            <tr><td><code>src/main.jsx</code></td><td>Entry point mounting <code>&lt;App /&gt;</code> into <code>#root</code></td></tr>
          </tbody>
        </table>
      </div>
      <footer>Wipro TalentNext FullStack Practice — Student: Raghavendra</footer>
    </div>
  );
}
