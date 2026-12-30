import http from 'node:http';
import fs from 'node:fs';
import path from 'node:path';
import { Readable } from 'node:stream';

const students = [
  { studentId: 1, studentName: 'Raghavendra', department: 'CSE', email: 'raghavendra@example.edu', marks: 92 },
  { studentId: 2, studentName: 'Ram', department: 'CSE', email: 'ram@example.edu', marks: 88 },
  { studentId: 3, studentName: 'Sita', department: 'ECE', email: 'sita@example.edu', marks: 95 },
  { studentId: 4, studentName: 'Laxman', department: 'IT', email: 'laxman@example.edu', marks: 84 },
  { studentId: 5, studentName: 'Roy', department: 'MECH', email: 'roy@example.edu', marks: 79 },
  { studentId: 6, studentName: 'Sunny', department: 'ECE', email: 'sunny@example.edu', marks: 91 },
];

// Exercise 5: Buffer, Stream & File System (fs) demo
const demoFile = path.join(path.dirname(new URL(import.meta.url).pathname.replace(/^\/([A-Za-z]:)/, '$1')), 'students_demo.txt');
const buf = Buffer.from('Raghavendra | CSE | 92 marks\n', 'utf8');
fs.writeFileSync(demoFile, buf);
console.log('[Buffer] bytes:', buf.length, '| text:', buf.toString('utf8').trim());
console.log('[fs] Read file:', fs.readFileSync(demoFile, 'utf8').trim());

const stream = Readable.from(['Chunk 1: Raghavendra', 'Chunk 2: Ram', 'Chunk 3: Sita']);
stream.on('data', (chunk) => console.log('[Stream]', chunk.toString()));

// Exercise 4 & 6: Node.js HTTP server returning JSON student information
const server = http.createServer((req, res) => {
  if (req.url === '/students') {
    res.writeHead(200, { 'Content-Type': 'application/json' });
    res.end(JSON.stringify(students));
  } else if (req.url === '/students/1') {
    res.writeHead(200, { 'Content-Type': 'application/json' });
    res.end(JSON.stringify(students[0]));
  } else {
    res.writeHead(200, { 'Content-Type': 'text/plain' });
    res.end('Hello from Basic Node.js HTTP Server - Student: Raghavendra');
  }
});

const PORT = process.env.PORT || 3001;
server.listen(PORT, '127.0.0.1', () => {
  console.log(`[HTTP Server] Running at http://localhost:${PORT}`);
});
