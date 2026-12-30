import React, { Component, useEffect, useRef, useState } from 'react';

class ClassLifecycleBox extends Component {
  state = { ticks: 0 };
  componentDidMount() { this.props.log('[Class] componentDidMount() executed'); }
  componentDidUpdate(prevProps, prevState) {
    if (prevState.ticks !== this.state.ticks) this.props.log(`[Class] componentDidUpdate() ticks=${this.state.ticks}`);
  }
  componentWillUnmount() { this.props.log('[Class] componentWillUnmount() cleanup'); }
  render() {
    return (
      <div style={{ padding: 12, borderRadius: 8, background: '#0b1120', border: '1px solid #334155' }}>
        <div><strong>Class Component Ticks:</strong> {this.state.ticks}</div>
        <button className="btn" style={{ marginTop: 8 }} onClick={() => this.setState((s) => ({ ticks: s.ticks + 1 }))}>Trigger Update</button>
      </div>
    );
  }
}

function EffectLifecycleBox({ log }) {
  const [count, setCount] = useState(0);
  useEffect(() => {
    log('[useEffect] mounted (componentDidMount equivalent)');
    return () => log('[useEffect] cleanup (componentWillUnmount equivalent)');
  }, [log]);
  useEffect(() => {
    if (count > 0) log(`[useEffect] updated count=${count} (componentDidUpdate equivalent)`);
  }, [count, log]);

  return (
    <div style={{ padding: 12, borderRadius: 8, background: '#0b1120', border: '1px solid #334155' }}>
      <div><strong>useEffect Counter:</strong> {count}</div>
      <button className="btn ok" style={{ marginTop: 8 }} onClick={() => setCount((c) => c + 1)}>Increment</button>
    </div>
  );
}

export default function App() {
  const [name, setName] = useState('Raghavendra');
  const [submitted, setSubmitted] = useState('Raghavendra (CSE) submitted via onSubmit');
  const [logs, setLogs] = useState(['[Init] Lifecycle monitor ready']);
  const [showClass, setShowClass] = useState(true);
  const inputRef = useRef(null);
  const bannerRef = useRef(null);

  const addLog = React.useCallback((msg) => setLogs((prev) => [msg, ...prev].slice(0, 6)), []);

  const handleFocusRead = () => {
    inputRef.current?.focus();
    const val = inputRef.current?.value || '';
    if (bannerRef.current) bannerRef.current.style.borderColor = '#10b981';
    addLog(`[useRef] Focused & read DOM value: "${val}"`);
  };

  return (
    <div className="page">
      <div className="topbar">
        <div>
          <h1>Day-17: React Events, Refs &amp; Lifecycle</h1>
          <div className="muted">onClick / onChange / onSubmit | useRef DOM Access | Class Lifecycle &amp; useEffect</div>
        </div>
        <span className="badge">Events + Refs + Hooks</span>
      </div>

      <div className="grid-2" style={{ marginBottom: 16 }}>
        <form className="card" onSubmit={(e) => { e.preventDefault(); setSubmitted(`${name} submitted via onSubmit`); addLog(`[onSubmit] Form submitted: ${name}`); }}>
          <h3 style={{ margin: '0 0 10px', color: '#38bdf8' }}>Ex 1 &amp; 2: Events &amp; useRef</h3>
          <input ref={inputRef} value={name} onChange={(e) => setName(e.target.value)} placeholder="Type student name..." />
          <div style={{ display: 'flex', gap: 8, marginTop: 10 }}>
            <button type="submit" className="btn">Submit (onSubmit)</button>
            <button type="button" className="btn ok" onClick={handleFocusRead}>Focus &amp; Read (useRef)</button>
          </div>
          <div ref={bannerRef} style={{ marginTop: 12, padding: 10, borderRadius: 8, border: '1px solid #334155', background: '#0b1120', fontSize: 13 }}>
            <strong>Latest Event:</strong> {submitted}
          </div>
        </form>

        <div className="card">
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: 10 }}>
            <h3 style={{ margin: 0, color: '#38bdf8' }}>Ex 3 &amp; 4: Lifecycle Methods vs useEffect</h3>
            <button className="btn sec" onClick={() => setShowClass((v) => !v)}>{showClass ? 'Unmount Class' : 'Mount Class'}</button>
          </div>
          <div className="grid-2">
            {showClass && <ClassLifecycleBox log={addLog} />}
            <EffectLifecycleBox log={addLog} />
          </div>
        </div>
      </div>

      <div className="card">
        <h3 style={{ margin: '0 0 8px', color: '#38bdf8' }}>Live Lifecycle &amp; Event Log</h3>
        <pre style={{ margin: 0, background: '#020617', color: '#6ee7b7', padding: 12, borderRadius: 8, fontSize: 12.5, lineHeight: 1.6 }}>
          {logs.join('\n')}
        </pre>
      </div>
      <footer>Day-17 Events, Refs &amp; Lifecycle — Student: Raghavendra</footer>
    </div>
  );
}
