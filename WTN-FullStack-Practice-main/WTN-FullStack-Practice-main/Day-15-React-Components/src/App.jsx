import React, { useState } from 'react';
import { STUDENTS } from './data/students.js';

function Header() {
  return (
    <div className="topbar">
      <div>
        <h1>Day-15: React Components &amp; JSX</h1>
        <div className="muted">Header | Footer | StudentList | StudentDetails | Reusable StudentCard</div>
      </div>
      <span className="badge">6 Student Records</span>
    </div>
  );
}

function StudentCard({ student, selected, onSelect }) {
  return (
    <div
      className="card"
      onClick={() => onSelect(student)}
      style={{ cursor: 'pointer', borderColor: selected ? '#38bdf8' : '#334155', background: selected ? '#162844' : '#1e293b' }}
    >
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <strong style={{ fontSize: 16 }}>{student.studentName}</strong>
        <span className="badge">{student.department}</span>
      </div>
      <div className="muted" style={{ marginTop: 6 }}>ID: {student.studentId} | Roll: {student.rollNo}</div>
      <div style={{ marginTop: 8, fontSize: 13 }}>Marks: <strong style={{ color: '#6ee7b7' }}>{student.marks}</strong></div>
    </div>
  );
}

function StudentList({ students, selectedId, onSelect }) {
  return (
    <div className="grid-3">
      {students.map((s) => (
        <StudentCard key={s.studentId} student={s} selected={s.studentId === selectedId} onSelect={onSelect} />
      ))}
    </div>
  );
}

function StudentDetails({ student }) {
  if (!student) return null;
  return (
    <div className="card" style={{ marginTop: 16, borderColor: '#10b981' }}>
      <h3 style={{ margin: '0 0 10px', color: '#6ee7b7' }}>Selected Student Details</h3>
      <div className="grid-3">
        <div><strong>Name:</strong> {student.studentName}</div>
        <div><strong>Department:</strong> {student.department}</div>
        <div><strong>Roll No:</strong> {student.rollNo}</div>
        <div><strong>Email:</strong> {student.email}</div>
        <div><strong>Marks:</strong> {student.marks} / 100</div>
        <div><strong>Status:</strong> {student.marks >= 40 ? 'PASS' : 'FAIL'}</div>
      </div>
    </div>
  );
}

function Footer() {
  return <footer>Student Management Portal — Day-15 Component Composition | Student: Raghavendra</footer>;
}

export default function App() {
  const [selected, setSelected] = useState(STUDENTS[0]);
  return (
    <div className="page">
      <Header />
      <StudentList students={STUDENTS} selectedId={selected.studentId} onSelect={setSelected} />
      <StudentDetails student={selected} />
      <Footer />
    </div>
  );
}
