import React from 'react';
import { BrowserRouter, Link, Navigate, Outlet, Route, Routes, useParams } from 'react-router-dom';

const STUDENTS = [
  { id: 1, name: 'Raghavendra', dept: 'CSE', email: 'raghavendra@example.edu', marks: 92 },
  { id: 2, name: 'Ram', dept: 'CSE', email: 'ram@example.edu', marks: 88 },
  { id: 3, name: 'Sita', dept: 'ECE', email: 'sita@example.edu', marks: 95 },
  { id: 4, name: 'Laxman', dept: 'IT', email: 'laxman@example.edu', marks: 84 },
  { id: 5, name: 'Roy', dept: 'MECH', email: 'roy@example.edu', marks: 79 },
  { id: 6, name: 'Sunny', dept: 'ECE', email: 'sunny@example.edu', marks: 91 },
];

function StudentsLayout() {
  return (
    <div className="grid-2">
      <div className="card">
        <h3 style={{ margin: '0 0 10px', color: '#38bdf8' }}>Nested Route: /students</h3>
        <div style={{ display: 'grid', gap: 6 }}>
          {STUDENTS.map((s) => (
            <Link key={s.id} to={`/students/${s.id}`} style={{ padding: '8px 12px', borderRadius: 8, background: '#0b1120', border: '1px solid #334155', color: '#f1f5f9', textDecoration: 'none' }}>
              #{s.id} <strong>{s.name}</strong> <span className="muted">({s.dept})</span>
            </Link>
          ))}
        </div>
      </div>
      <div className="card" style={{ borderColor: '#10b981' }}>
        <Outlet />
      </div>
    </div>
  );
}

function StudentDetail() {
  const { id } = useParams();
  const s = STUDENTS.find((x) => String(x.id) === id);
  if (!s) return <div>Student not found</div>;
  return (
    <div>
      <span className="badge">Dynamic Route: /students/{id}</span>
      <h2 style={{ color: '#6ee7b7', margin: '10px 0 8px' }}>{s.name}</h2>
      <div style={{ lineHeight: 2 }}>
        <div><strong>Student ID:</strong> {s.id}</div>
        <div><strong>Department:</strong> {s.dept}</div>
        <div><strong>Email:</strong> {s.email}</div>
        <div><strong>Marks:</strong> {s.marks} / 100</div>
      </div>
    </div>
  );
}

export default function App() {
  return (
    <BrowserRouter>
      <div className="page">
        <div className="topbar">
          <div>
            <h1>Day-21: Nested &amp; Dynamic Routing + Node.js</h1>
            <div className="muted">React Router Nested Outlet (/students/:id) + Node.js http / JSON / Buffer / Stream / fs</div>
          </div>
          <span className="badge">Routing + Node.js</span>
        </div>
        <Routes>
          <Route path="/" element={<Navigate to="/students/1" replace />} />
          <Route path="/students" element={<StudentsLayout />}>
            <Route path=":id" element={<StudentDetail />} />
          </Route>
        </Routes>
        <footer>Day-21 Routing &amp; Node.js — Student: Raghavendra</footer>
      </div>
    </BrowserRouter>
  );
}
