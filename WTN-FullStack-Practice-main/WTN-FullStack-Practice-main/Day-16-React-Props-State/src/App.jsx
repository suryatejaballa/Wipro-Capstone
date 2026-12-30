import React, { useState } from 'react';

const DATA = [
  { id: 1, name: 'Raghavendra', department: 'CSE', marks: 92 },
  { id: 2, name: 'Ram', department: 'CSE', marks: 88 },
  { id: 3, name: 'Sita', department: 'ECE', marks: 95 },
  { id: 4, name: 'Laxman', department: 'IT', marks: 84 },
  { id: 5, name: 'Roy', department: 'MECH', marks: 79 },
  { id: 6, name: 'Sunny', department: 'ECE', marks: 91 },
];

function StudentCard({ id, name, department, marks }) {
  return (
    <div style={{ padding: 10, borderRadius: 8, background: '#0b1120', border: '1px solid #334155' }}>
      <div style={{ display: 'flex', justifyContent: 'space-between' }}><strong>#{id} {name}</strong><span className="badge">{department}</span></div>
      <div className="muted" style={{ marginTop: 4 }}>Marks: <strong style={{ color: '#6ee7b7' }}>{marks}</strong></div>
    </div>
  );
}

export default function App() {
  const [count, setCount] = useState(5);
  const [m1, setM1] = useState(92);
  const [m2, setM2] = useState(88);
  const [m3, setM3] = useState(95);
  const [query, setQuery] = useState('ra');

  const total = Number(m1) + Number(m2) + Number(m3);
  const avg = (total / 3).toFixed(2);
  const pass = avg >= 40;
  const filtered = DATA.filter((s) => s.name.toLowerCase().includes(query.toLowerCase()) || s.department.toLowerCase().includes(query.toLowerCase()));

  return (
    <div className="page">
      <div className="topbar">
        <div>
          <h1>Day-16: React Props &amp; State</h1>
          <div className="muted">StudentCard (Props) | Counter (useState) | Marks Calculator | Student Search</div>
        </div>
        <span className="badge">useState &amp; Props</span>
      </div>

      <div className="grid-2" style={{ marginBottom: 16 }}>
        <div className="card">
          <h3 style={{ margin: '0 0 10px', color: '#38bdf8' }}>Ex 2: Counter (useState)</h3>
          <div style={{ fontSize: 42, fontWeight: 800, marginBottom: 10, color: '#7dd3fc' }}>{count}</div>
          <div style={{ display: 'flex', gap: 8 }}>
            <button className="btn ok" onClick={() => setCount((c) => c + 1)}>+ Increment</button>
            <button className="btn sec" onClick={() => setCount((c) => c - 1)}>- Decrement</button>
            <button className="btn err" onClick={() => setCount(0)}>Reset</button>
          </div>
        </div>

        <div className="card">
          <h3 style={{ margin: '0 0 10px', color: '#38bdf8' }}>Ex 3: Marks Calculator</h3>
          <div className="grid-3" style={{ marginBottom: 12 }}>
            <div><label className="muted">Java</label><input type="number" value={m1} onChange={(e) => setM1(e.target.value)} /></div>
            <div><label className="muted">React</label><input type="number" value={m2} onChange={(e) => setM2(e.target.value)} /></div>
            <div><label className="muted">DBMS</label><input type="number" value={m3} onChange={(e) => setM3(e.target.value)} /></div>
          </div>
          <div style={{ display: 'flex', gap: 16, alignItems: 'center', fontSize: 14 }}>
            <span>Total: <strong>{total}</strong></span>
            <span>Average: <strong>{avg}%</strong></span>
            <span className="badge" style={{ background: pass ? '#065f46' : '#7f1d1d', color: pass ? '#6ee7b7' : '#fecaca' }}>{pass ? 'PASS' : 'FAIL'}</span>
          </div>
        </div>
      </div>

      <div className="card">
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: 12, gap: 16 }}>
          <h3 style={{ margin: 0, color: '#38bdf8' }}>Ex 1 &amp; 4: StudentCard (Props) &amp; Live Search</h3>
          <input style={{ maxWidth: 280 }} placeholder="Search name or dept..." value={query} onChange={(e) => setQuery(e.target.value)} />
        </div>
        <div className="grid-3">
          {filtered.map((s) => <StudentCard key={s.id} {...s} />)}
        </div>
      </div>
      <footer>Day-16 Props &amp; State — Student: Raghavendra</footer>
    </div>
  );
}
