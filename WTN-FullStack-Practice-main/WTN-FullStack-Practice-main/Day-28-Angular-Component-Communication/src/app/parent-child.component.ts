import { Component, EventEmitter, Input, Output } from '@angular/core';

@Component({
  selector: 'app-student-card',
  standalone: true,
  template: `
    <div (click)="selected.emit(student)">
      <strong>{{ student.name }}</strong> ({{ student.dept }}) — Marks: {{ student.marks }}
    </div>
  `
})
export class StudentCardComponent {
  @Input() student!: { id: number; name: string; dept: string; marks: number };
  @Output() selected = new EventEmitter<any>();
}

@Component({
  selector: 'app-parent',
  standalone: true,
  imports: [StudentCardComponent],
  template: `
    <h3>Parent Component</h3>
    @for (s of students; track s.id) {
      <app-student-card [student]="s" (selected)="onSelect($event)"></app-student-card>
    }
    <p>Selected via @Output EventEmitter: {{ active?.name }} ({{ active?.marks }})</p>
  `
})
export class ParentComponent {
  students = [
    { id: 1, name: 'Raghavendra', dept: 'CSE', marks: 92 },
    { id: 2, name: 'Ram', dept: 'CSE', marks: 88 },
    { id: 3, name: 'Sita', dept: 'ECE', marks: 95 },
    { id: 4, name: 'Laxman', dept: 'IT', marks: 84 },
    { id: 5, name: 'Roy', dept: 'MECH', marks: 79 },
    { id: 6, name: 'Sunny', dept: 'ECE', marks: 91 },
  ];
  active = this.students[0];
  onSelect(s: any) { this.active = s; }
}
