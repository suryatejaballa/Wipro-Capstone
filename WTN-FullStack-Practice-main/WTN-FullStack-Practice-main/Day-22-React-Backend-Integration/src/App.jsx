import React, { useEffect, useState } from 'react';

const EMPTY = { studentName: '', department: 'CSE', email: '', marks: '' };

export default function App() {
  const [students, setStudents] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [search, setSearch] = useState('');
  const [form, setForm] = useState(EMPTY);
  const [editId, setEditId] = useState(null);

  const loadStudents = async () => {
    setLoading(true);
    setError('');
    try {
      const res = await fetch('/students');
      if (!res.ok) throw new Error(`HTTP ${res.status}`);
      setStudents(await res.json());
    } catch (e) {
      setError(`Backend connection failed: ${e.message}`);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => { loadStudents(); }, []);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    const payload = { ...form, marks: Number(form.marks) };
    const url = editId ? `/students/${editId}` : '/students';
    const method = editId ? 'PUT' : 'POST';
    try {
      const res = await fetch(url, { method, headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(payload) });
      if (!res.ok) throw new Error(`HTTP ${res.status}`);
      setForm(EMPTY);
      setEditId(null);
      await loadStudents();
    } catch (err) {
      setError(`Save failed: ${err.message}`);
    }
  };

  const handleDelete = async (id) => {
    try {
      const res = await fetch(`/students/${id}`, { method: 'DELETE' });
      if (!res.ok) throw new Error(`HTTP ${res.status}`);
      await loadStudents();
    } catch (err) {
      setError(`Delete failed: ${err.message}`);
    }
  };

  const filtered = students.filter((s) =>
    s.studentName.toLowerCase().includes(search.toLowerCase()) ||
    s.department.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div className="page">
      <div className="topbar">
        <div>
          <h1>Day-22: React + Spring Boot Student Management</h1>
          <div className="muted">Full CRUD + Search | Connected LIVE to Spring Boot REST API (GET / POST / PUT / DELETE /students)</div>
        </div>
        <span className="badge" style={{ background: '#065f46', color: '#6ee7b7' }}>Backend Connected: :8081</span>
      </div>

      {error && <div className="card" style={{ borderColor: '#ef4444', color: '#fca5a5', marginBottom: 14 }}>{error}</div>}

      <form className="card" onSubmit={handleSubmit} style={{ marginBottom: 16 }}>
        <h3 style={{ margin: '0 0 10px', color: '#38bdf8' }}>{editId ? `Update Student #${editId}` : 'Register New Student'}</h3>
        <div style={{ display: 'grid', gridTemplateColumns: '1.3fr 0.8fr 1.4fr 0.7fr auto', gap: 10, alignItems: 'center' }}>
          <input required placeholder="Student Name" value={form.studentName} onChange={(e) => setForm({ ...form, studentName: e.target.value })} />
          <select value={form.department} onChange={(e) => setForm({ ...form, department: e.target.value })}>
            <option>CSE</option><option>ECE</option><option>IT</option><option>MECH</option>
          </select>
          <input required type="email" placeholder="Email" value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} />
          <input required type="number" min="0" max="100" placeholder="Marks" value={form.marks} onChange={(e) => setForm({ ...form, marks: e.target.value })} />
          <button type="submit" className="btn ok">{editId ? 'Update' : 'Add Student'}</button>
        </div>
      </form>

      <div className="card">
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: 12 }}>
          <h3 style={{ margin: 0, color: '#38bdf8' }}>Students from Spring Boot API ({filtered.length})</h3>
          <input style={{ maxWidth: 260 }} placeholder="Search by name or dept..." value={search} onChange={(e) => setSearch(e.target.value)} />
        </div>
        {loading ? <div className="muted">Loading students from backend...</div> : (
          <table>
            <thead><tr><th>ID</th><th>Name</th><th>Department</th><th>Email</th><th>Marks</th><th>Actions</th></tr></thead>
            <tbody>
              {filtered.map((s) => (
                <tr key={s.studentId}>
                  <td>{s.studentId}</td><td><strong>{s.studentName}</strong></td>
                  <td><span className="badge">{s.department}</span></td>
                  <td>{s.email}</td><td><strong style={{ color: '#6ee7b7' }}>{s.marks}</strong></td>
                  <td style={{ display: 'flex', gap: 6 }}>
                    <button className="btn sec" onClick={() => { setEditId(s.studentId); setForm({ studentName: s.studentName, department: s.department, email: s.email, marks: s.marks }); }}>Edit</button>
                    <button className="btn err" onClick={() => handleDelete(s.studentId)}>Delete</button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>
      <footer>Day-22 FullStack React + Spring Boot Integration — Student: Raghavendra</footer>
    </div>
  );
}
