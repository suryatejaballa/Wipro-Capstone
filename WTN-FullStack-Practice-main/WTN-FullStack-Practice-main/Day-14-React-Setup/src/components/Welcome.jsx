import React from 'react';

export default function Welcome({ student }) {
  return (
    <div className="card" style={{ borderColor: '#38bdf8' }}>
      <h2 style={{ margin: '0 0 8px', color: '#7dd3fc' }}>Welcome, {student.studentName}!</h2>
      <p className="muted" style={{ margin: '0 0 14px' }}>
        Your Vite + React Student Management project is up and running.
      </p>
      <div className="grid-2">
        <div><strong>Student ID:</strong> {student.studentId}</div>
        <div><strong>Department:</strong> {student.department}</div>
        <div><strong>Email:</strong> {student.email}</div>
        <div><strong>Marks:</strong> {student.marks} / 100</div>
      </div>
    </div>
  );
}
