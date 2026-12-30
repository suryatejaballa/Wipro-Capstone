import { Injectable } from '@angular/core';

export interface Student { id: number; name: string; dept: string; email: string; marks: number; }

@Injectable({ providedIn: 'root' })
export class StudentService {
  private students: Student[] = [
    { id: 1, name: 'Raghavendra', dept: 'CSE', email: 'raghavendra@example.edu', marks: 92 },
    { id: 2, name: 'Ram', dept: 'CSE', email: 'ram@example.edu', marks: 88 },
    { id: 3, name: 'Sita', dept: 'ECE', email: 'sita@example.edu', marks: 95 },
    { id: 4, name: 'Laxman', dept: 'IT', email: 'laxman@example.edu', marks: 84 },
    { id: 5, name: 'Roy', dept: 'MECH', email: 'roy@example.edu', marks: 79 },
    { id: 6, name: 'Sunny', dept: 'ECE', email: 'sunny@example.edu', marks: 91 },
  ];

  getStudents(): Student[] { return [...this.students]; }
  getStudentById(id: number): Student | undefined { return this.students.find(s => s.id === id); }
  addStudent(s: Omit<Student, 'id'>): Student { const created = { id: this.students.length + 1, ...s }; this.students.push(created); return created; }
  updateStudent(id: number, patch: Partial<Student>): void {
    const idx = this.students.findIndex(s => s.id === id);
    if (idx >= 0) this.students[idx] = { ...this.students[idx], ...patch };
  }
  deleteStudent(id: number): void { this.students = this.students.filter(s => s.id !== id); }
}
