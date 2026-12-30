import React, { useEffect } from 'react';

// Higher Order Component: withLogger
function withLogger(WrappedComponent, label) {
  return function LoggedComponent(props) {
    useEffect(() => {
      console.log(`[withLogger] ${label} mounted with props:`, props);
    }, [props]);
    return (
      <div className="card" style={{ borderColor: '#38bdf8' }}>
        <div style={{ display: 'flex', justifyContent: 'space-between', marginBottom: 8 }}>
          <strong style={{ color: '#7dd3fc' }}>{label}</strong>
          <span className="badge">Wrapped by withLogger HOC</span>
        </div>
        <WrappedComponent {...props} />
      </div>
    );
  };
}

function StudentList({ items }) {
  return (
    <ul style={{ margin: 0, paddingLeft: 18, lineHeight: 1.8 }}>
      {items.map((s) => <li key={s.id}>{s.name} — {s.dept} ({s.marks}%)</li>)}
    </ul>
  );
}

function CourseList({ items }) {
  return (
    <ul style={{ margin: 0, paddingLeft: 18, lineHeight: 1.8 }}>
      {items.map((c) => <li key={c.id}>{c.name} ({c.credits} credits)</li>)}
    </ul>
  );
}

const LoggedStudentList = withLogger(StudentList, 'StudentList');
const LoggedCourseList = withLogger(CourseList, 'CourseList');

// Render Props Component
function TopScorerProvider({ students, minMarks, render }) {
  const filtered = students.filter((s) => s.marks >= minMarks);
  return render(filtered);
}

const STUDENTS = [
  { id: 1, name: 'Raghavendra', dept: 'CSE', marks: 92 },
  { id: 2, name: 'Ram', dept: 'CSE', marks: 88 },
  { id: 3, name: 'Sita', dept: 'ECE', marks: 95 },
  { id: 4, name: 'Sunny', dept: 'ECE', marks: 91 },
];
const COURSES = [
  { id: 1, name: 'Spring Boot', credits: 4 },
  { id: 2, name: 'React JS', credits: 4 },
  { id: 3, name: 'Database Systems', credits: 3 },
];

export default function App() {
  return (
    <div className="page">
      <div className="topbar">
        <div>
          <h1>Day-19: Higher Order Components &amp; Render Props</h1>
          <div className="muted">withLogger(StudentList) | withLogger(CourseList) | Render Props | Comparison</div>
        </div>
        <span className="badge">Advanced Patterns</span>
      </div>

      <div className="grid-2" style={{ marginBottom: 16 }}>
        <LoggedStudentList items={STUDENTS} />
        <LoggedCourseList items={COURSES} />
      </div>

      <div className="card" style={{ marginBottom: 16, borderColor: '#10b981' }}>
        <h3 style={{ margin: '0 0 8px', color: '#6ee7b7' }}>Render Props Pattern: TopScorerProvider (marks &gt;= 90)</h3>
        <TopScorerProvider
          students={STUDENTS}
          minMarks={90}
          render={(top) => (
            <div className="grid-3">
              {top.map((s) => (
                <div key={s.id} style={{ padding: 10, borderRadius: 8, background: '#0b1120', border: '1px solid #10b981' }}>
                  <strong>{s.name}</strong> ({s.dept}) — <span style={{ color: '#6ee7b7' }}>{s.marks}%</span>
                </div>
              ))}
            </div>
          )}
        />
      </div>

      <div className="card">
        <h3 style={{ margin: '0 0 10px', color: '#38bdf8' }}>Pattern Comparison</h3>
        <table>
          <thead><tr><th>Aspect</th><th>Normal Component</th><th>Higher Order Component (HOC)</th><th>Render Props</th></tr></thead>
          <tbody>
            <tr><td>Purpose</td><td>Renders UI directly</td><td>Enhances/wraps a component with shared logic</td><td>Shares data/logic via a function prop</td></tr>
            <tr><td>Composition</td><td>Direct JSX nesting</td><td>Wrapper function <code>withLogger(Comp)</code></td><td><code>{'render={(data) => <UI />}'}</code></td></tr>
            <tr><td>Flexibility</td><td>Low reuse of cross-cutting logic</td><td>Reusable across components; prop collision risk</td><td>High runtime flexibility; explicit data flow</td></tr>
          </tbody>
        </table>
      </div>
      <footer>Day-19 HOC &amp; Render Props — Student: Raghavendra</footer>
    </div>
  );
}
