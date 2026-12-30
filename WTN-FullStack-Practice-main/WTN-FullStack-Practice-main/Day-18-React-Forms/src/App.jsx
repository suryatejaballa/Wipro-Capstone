import React, { useRef, useState } from 'react';

export default function App() {
  // Controlled Registration Form
  const [form, setForm] = useState({
    studentName: 'Raghavendra',
    rollNo: '22CS001',
    email: 'raghavendra@example.edu',
    department: 'CSE',
    gender: 'Male',
  });
  const [errors, setErrors] = useState({});
  const [submittedList, setSubmittedList] = useState([
    { studentName: 'Raghavendra', rollNo: '22CS001', email: 'raghavendra@example.edu', department: 'CSE', gender: 'Male' },
    { studentName: 'Sita', rollNo: '22EC003', email: 'sita@example.edu', department: 'ECE', gender: 'Female' },
  ]);

  // Uncontrolled Form using useRef
  const noteNameRef = useRef(null);
  const noteDeptRef = useRef(null);
  const [uncontrolledMsg, setUncontrolledMsg] = useState('Uncontrolled ref ready (reads DOM only on submit)');

  const validate = () => {
    const e = {};
    if (!form.studentName.trim()) e.studentName = 'Student name is required';
    if (!/^\d{2}[A-Z]{2}\d{3}$/.test(form.rollNo)) e.rollNo = 'Roll No must match format e.g. 22CS001';
    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(form.email)) e.email = 'Valid email is required';
    if (!form.department) e.department = 'Department is required';
    setErrors(e);
    return Object.keys(e).length === 0;
  };

  const handleSubmit = (ev) => {
    ev.preventDefault();
    if (!validate()) return;
    setSubmittedList((prev) => [{ ...form }, ...prev]);
  };

  return (
    <div className="page">
      <div className="topbar">
        <div>
          <h1>Day-18: Composable Components &amp; Form Handling</h1>
          <div className="muted">Student Registration Form | Controlled vs Uncontrolled | Validation</div>
        </div>
        <span className="badge">Form Validation</span>
      </div>

      <div className="grid-2" style={{ marginBottom: 16 }}>
        <form className="card" onSubmit={handleSubmit}>
          <h3 style={{ margin: '0 0 12px', color: '#38bdf8' }}>Controlled Student Registration Form</h3>
          <div style={{ display: 'grid', gap: 10 }}>
            <div>
              <label className="muted">Student Name *</label>
              <input value={form.studentName} onChange={(e) => setForm({ ...form, studentName: e.target.value })} />
              {errors.studentName && <div style={{ color: '#fca5a5', fontSize: 12 }}>{errors.studentName}</div>}
            </div>
            <div className="grid-2">
              <div>
                <label className="muted">Roll Number (22CS001) *</label>
                <input value={form.rollNo} onChange={(e) => setForm({ ...form, rollNo: e.target.value })} />
                {errors.rollNo && <div style={{ color: '#fca5a5', fontSize: 12 }}>{errors.rollNo}</div>}
              </div>
              <div>
                <label className="muted">Department *</label>
                <select value={form.department} onChange={(e) => setForm({ ...form, department: e.target.value })}>
                  <option>CSE</option><option>ECE</option><option>IT</option><option>MECH</option>
                </select>
              </div>
            </div>
            <div>
              <label className="muted">Email *</label>
              <input value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} />
              {errors.email && <div style={{ color: '#fca5a5', fontSize: 12 }}>{errors.email}</div>}
            </div>
            <div>
              <label className="muted">Gender *</label>
              <select value={form.gender} onChange={(e) => setForm({ ...form, gender: e.target.value })}>
                <option>Male</option><option>Female</option><option>Other</option>
              </select>
            </div>
            <button type="submit" className="btn ok">Register Student</button>
          </div>
        </form>

        <div className="card">
          <h3 style={{ margin: '0 0 12px', color: '#38bdf8' }}>Uncontrolled Component (useRef)</h3>
          <form onSubmit={(e) => { e.preventDefault(); setUncontrolledMsg(`Submitted via DOM ref: ${noteNameRef.current.value} (${noteDeptRef.current.value})`); }}>
            <div style={{ display: 'grid', gap: 10 }}>
              <div><label className="muted">Quick Student Name (defaultValue)</label><input ref={noteNameRef} defaultValue="Ram" /></div>
              <div><label className="muted">Department (defaultValue)</label><input ref={noteDeptRef} defaultValue="CSE" /></div>
              <button type="submit" className="btn">Read Uncontrolled Values</button>
            </div>
          </form>
          <div style={{ marginTop: 12, padding: 10, borderRadius: 8, background: '#0b1120', border: '1px solid #334155', fontSize: 13 }}>{uncontrolledMsg}</div>
        </div>
      </div>

      <div className="card">
        <h3 style={{ margin: '0 0 10px', color: '#6ee7b7' }}>Submitted Student Details</h3>
        <table>
          <thead><tr><th>Name</th><th>Roll No</th><th>Email</th><th>Department</th><th>Gender</th></tr></thead>
          <tbody>
            {submittedList.map((s, i) => (
              <tr key={i}><td>{s.studentName}</td><td>{s.rollNo}</td><td>{s.email}</td><td>{s.department}</td><td>{s.gender}</td></tr>
            ))}
          </tbody>
        </table>
      </div>
      <footer>Day-18 Forms &amp; Validation — Student: Raghavendra</footer>
    </div>
  );
}
