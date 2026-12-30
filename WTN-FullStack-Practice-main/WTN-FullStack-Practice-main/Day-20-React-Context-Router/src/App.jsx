import React, { createContext, useContext, useState } from 'react';
import { BrowserRouter, Link, Navigate, Route, Routes, useLocation } from 'react-router-dom';

const AuthContext = createContext(null);

function AuthProvider({ children }) {
  const [user, setUser] = useState({ name: 'Raghavendra', role: 'STUDENT', email: 'raghavendra@example.edu' });
  const login = (name = 'Raghavendra') => setUser({ name, role: 'STUDENT', email: `${name.toLowerCase()}@example.edu` });
  const logout = () => setUser(null);
  return <AuthContext.Provider value={{ user, login, logout }}>{children}</AuthContext.Provider>;
}

function ProtectedRoute({ children }) {
  const { user } = useContext(AuthContext);
  return user ? children : <Navigate to="/login" replace />;
}

function NavBar() {
  const { user, logout } = useContext(AuthContext);
  const { pathname } = useLocation();
  const cls = (p) => (pathname === p ? 'active' : '');
  return (
    <div className="topbar">
      <div>
        <h1 style={{ fontSize: 21 }}>Day-20: Context API &amp; React Router</h1>
        <nav style={{ display: 'flex', gap: 6, marginTop: 8 }}>
          <Link className={cls('/')} to="/">Home</Link>
          <Link className={cls('/student')} to="/student">Student</Link>
          <Link className={cls('/courses')} to="/courses">Courses</Link>
          <Link className={cls('/dashboard')} to="/dashboard">Dashboard (Protected)</Link>
          <Link className={cls('/about')} to="/about">About</Link>
        </nav>
      </div>
      <div style={{ display: 'flex', alignItems: 'center', gap: 10 }}>
        {user ? (
          <>
            <span className="badge">Signed in: {user.name}</span>
            <button className="btn sec" onClick={logout}>Logout</button>
          </>
        ) : (
          <Link className="btn" to="/login">Login</Link>
        )}
      </div>
    </div>
  );
}

const Home = () => (
  <div className="card">
    <h2 style={{ marginTop: 0, color: '#38bdf8' }}>Welcome to Student Management Portal</h2>
    <p className="muted">Built with React Router v6 navigation, Context API authentication state, and Protected Routes.</p>
    <div className="grid-3">
      <div className="card"><strong>Routes</strong><div className="muted">Home, Student, Courses, About, Dashboard</div></div>
      <div className="card"><strong>Auth Context</strong><div className="muted">Shared user state via useContext(AuthContext)</div></div>
      <div className="card"><strong>Protected Route</strong><div className="muted">Redirects guests to /login automatically</div></div>
    </div>
  </div>
);

const StudentPage = () => (
  <div className="card"><h2 style={{ marginTop: 0, color: '#38bdf8' }}>Students</h2>
    <table><thead><tr><th>ID</th><th>Name</th><th>Dept</th><th>Marks</th></tr></thead><tbody>
      <tr><td>1</td><td>Raghavendra</td><td>CSE</td><td>92</td></tr>
      <tr><td>2</td><td>Ram</td><td>CSE</td><td>88</td></tr>
      <tr><td>3</td><td>Sita</td><td>ECE</td><td>95</td></tr>
      <tr><td>4</td><td>Laxman</td><td>IT</td><td>84</td></tr>
      <tr><td>5</td><td>Roy</td><td>MECH</td><td>79</td></tr>
      <tr><td>6</td><td>Sunny</td><td>ECE</td><td>91</td></tr>
    </tbody></table>
  </div>
);

const CoursesPage = () => (
  <div className="card"><h2 style={{ marginTop: 0, color: '#38bdf8' }}>Courses</h2>
    <ul><li>Spring Boot (4 credits)</li><li>React JS (4 credits)</li><li>Database Systems (3 credits)</li><li>Cloud Computing (3 credits)</li></ul>
  </div>
);

const AboutPage = () => (
  <div className="card"><h2 style={{ marginTop: 0, color: '#38bdf8' }}>About</h2>
    <p className="muted">WTN FullStack Practice — Day-20 Context API &amp; React Router by Raghavendra.</p>
  </div>
);

function Dashboard() {
  const { user } = useContext(AuthContext);
  return (
    <div className="card" style={{ borderColor: '#10b981' }}>
      <h2 style={{ marginTop: 0, color: '#6ee7b7' }}>Protected Student Dashboard</h2>
      <p>Authenticated User: <strong>{user.name}</strong> ({user.email}) — Role: <span className="badge">{user.role}</span></p>
      <div className="grid-3">
        <div className="card"><strong>Enrolled Courses</strong><div style={{ fontSize: 28, color: '#7dd3fc' }}>3</div></div>
        <div className="card"><strong>Current Marks</strong><div style={{ fontSize: 28, color: '#6ee7b7' }}>92%</div></div>
        <div className="card"><strong>Grade</strong><div style={{ fontSize: 28, color: '#fcd34d' }}>A+</div></div>
      </div>
    </div>
  );
}

function LoginPage() {
  const { login } = useContext(AuthContext);
  return (
    <div className="card">
      <h2 style={{ marginTop: 0, color: '#38bdf8' }}>Login Required</h2>
      <button className="btn ok" onClick={() => login('Raghavendra')}>Sign in as Raghavendra</button>
    </div>
  );
}

export default function App() {
  return (
    <AuthProvider>
      <BrowserRouter>
        <div className="page">
          <NavBar />
          <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/student" element={<StudentPage />} />
            <Route path="/courses" element={<CoursesPage />} />
            <Route path="/about" element={<AboutPage />} />
            <Route path="/login" element={<LoginPage />} />
            <Route path="/dashboard" element={<ProtectedRoute><Dashboard /></ProtectedRoute>} />
          </Routes>
          <footer>Day-20 Context API &amp; React Router — Student: Raghavendra</footer>
        </div>
      </BrowserRouter>
    </AuthProvider>
  );
}
