import React, { useEffect, useState } from 'react';

export default function App() {
  const [auth, setAuth] = useState(() => {
    try { return JSON.parse(localStorage.getItem('wtn_jwt_auth') || 'null'); } catch { return null; }
  });
  const [username, setUsername] = useState('raghavendra');
  const [password, setPassword] = useState('admin123');
  const [err, setErr] = useState('');
  const [students, setStudents] = useState([]);
  const [courses, setCourses] = useState([]);
  const [marks, setMarks] = useState([]);
  const [notes, setNotes] = useState([]);

  const fetchAll = async (token) => {
    const h = { Authorization: `Bearer ${token}` };
    const [s, c, m, n] = await Promise.all([
      fetch('/api/students', { headers: h }).then((r) => r.json()),
      fetch('/api/courses', { headers: h }).then((r) => r.json()),
      fetch('/api/marks', { headers: h }).then((r) => r.json()),
      fetch('/api/notifications', { headers: h }).then((r) => r.json()),
    ]);
    setStudents(s); setCourses(c); setMarks(m); setNotes(n);
  };

  useEffect(() => {
    const params = new URLSearchParams(window.location.search);
    if (params.get('autologin') === 'admin' && !auth) {
      handleLogin(null, 'raghavendra', 'admin123');
    } else if (auth?.token) {
      fetchAll(auth.token);
    }
  }, []);

  const handleLogin = async (e, u = username, p = password) => {
    e?.preventDefault();
    setErr('');
    const res = await fetch('/api/auth/login', {
      method: 'POST', headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ username: u, password: p }),
    });
    const data = await res.json();
    if (!res.ok) { setErr(data.error || 'Login failed'); return; }
    localStorage.setItem('wtn_jwt_auth', JSON.stringify(data));
    setAuth(data);
    await fetchAll(data.token);
  };

  if (!auth) {
    return (
      <div className="page" style={{ maxWidth: 460, paddingTop: 80 }}>
        <div className="card" style={{ borderColor: '#38bdf8' }}>
          <h1 style={{ fontSize: 22, margin: '0 0 6px' }}>Mini Project Login (JWT Auth)</h1>
          <p className="muted" style={{ margin: '0 0 18px' }}>Student Management Full-Stack Microservices</p>
          {err && <div style={{ color: '#fca5a5', marginBottom: 10 }}>{err}</div>}
          <form onSubmit={handleLogin} style={{ display: 'grid', gap: 12 }}>
            <div><label className="muted">Username</label><input value={username} onChange={(e) => setUsername(e.target.value)} /></div>
            <div><label className="muted">Password</label><input type="password" value={password} onChange={(e) => setPassword(e.target.value)} /></div>
            <button type="submit" className="btn ok">Sign In &amp; Get JWT Token</button>
          </form>
          <div className="muted" style={{ marginTop: 14, fontSize: 12 }}>
            Demo: <code>raghavendra/admin123</code> (ADMIN) | <code>faculty/faculty123</code> | <code>ram/student123</code>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="page">
      <div className="topbar">
        <div>
          <h1>Mini Project: Student Management Platform</h1>
          <div className="muted">JWT Authenticated | Role-Based Access Control | Microservices + Kafka Notifications</div>
        </div>
        <div style={{ display: 'flex', gap: 10, alignItems: 'center' }}>
          <span className="badge" style={{ background: '#065f46', color: '#6ee7b7' }}>{auth.username} ({auth.role})</span>
          <button className="btn sec" onClick={() => { localStorage.removeItem('wtn_jwt_auth'); setAuth(null); }}>Logout</button>
        </div>
      </div>

      <div className="grid-3" style={{ marginBottom: 14 }}>
        <div className="card"><div className="muted">Students</div><div style={{ fontSize: 30, fontWeight: 800, color: '#7dd3fc' }}>{students.length}</div></div>
        <div className="card"><div className="muted">Courses</div><div style={{ fontSize: 30, fontWeight: 800, color: '#6ee7b7' }}>{courses.length}</div></div>
        <div className="card"><div className="muted">JWT Security</div><div style={{ fontSize: 18, fontWeight: 700, color: '#fcd34d', marginTop: 6 }}>HS256 Active</div></div>
      </div>

      <div className="grid-2" style={{ marginBottom: 14 }}>
        <div className="card">
          <h3 style={{ margin: '0 0 8px', color: '#38bdf8' }}>Students &amp; Marks</h3>
          <table>
            <thead><tr><th>ID</th><th>Name</th><th>Dept</th><th>Marks</th></tr></thead>
            <tbody>
              {students.map((s) => <tr key={s.studentId}><td>{s.studentId}</td><td><strong>{s.studentName}</strong></td><td>{s.department}</td><td style={{ color: '#6ee7b7' }}><strong>{s.marks}</strong></td></tr>)}
            </tbody>
          </table>
        </div>
        <div className="card">
          <h3 style={{ margin: '0 0 8px', color: '#38bdf8' }}>Courses</h3>
          <table>
            <thead><tr><th>Course</th><th>Credits</th><th>Dept</th></tr></thead>
            <tbody>
              {courses.map((c) => <tr key={c.courseId}><td><strong>{c.courseName}</strong></td><td>{c.credits}</td><td>{c.department}</td></tr>)}
            </tbody>
          </table>
        </div>
      </div>

      <div className="card">
        <h3 style={{ margin: '0 0 8px', color: '#6ee7b7' }}>Live Kafka Event Notifications (student-events)</h3>
        {notes.map((n, i) => <div key={i} style={{ padding: '6px 10px', marginBottom: 6, background: '#0b1120', borderRadius: 6, borderLeft: '3px solid #10b981', fontSize: 13 }}>{n}</div>)}
      </div>
      <footer>Mini Project End-to-End FullStack Application — Student: Raghavendra | Spring Security HS256 JWT</footer>
    </div>
  );
}
