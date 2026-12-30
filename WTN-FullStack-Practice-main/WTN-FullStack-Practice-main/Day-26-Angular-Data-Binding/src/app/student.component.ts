import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-student',
  standalone: true,
  imports: [FormsModule],
  template: `
    <h2>{{ title }}</h2>
    <img [src]="avatarUrl" [alt]="studentName" width="64" />
    <p>Student: {{ studentName }} | Dept: {{ department }} | Marks: {{ marks }}</p>
    <input [(ngModel)]="studentName" placeholder="Edit name (ngModel)" />
    <button (click)="boostMarks()">Add +2 Bonus Marks</button>
    <p>Status: {{ statusMessage }}</p>
  `
})
export class StudentComponent {
  title = 'Student Profile Page (Day-26)';
  studentName = 'Raghavendra';
  department = 'CSE';
  marks = 92;
  avatarUrl = 'assets/student.png';
  statusMessage = 'Ready';

  boostMarks() {
    this.marks = Math.min(100, this.marks + 2);
    this.statusMessage = `Updated marks to ${this.marks} via event binding!`;
  }
}
