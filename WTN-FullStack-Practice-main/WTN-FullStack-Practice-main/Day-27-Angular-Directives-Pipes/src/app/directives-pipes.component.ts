import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-directives-pipes',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <select [(ngModel)]="selectedDept">
      <option value="ALL">All Departments</option>
      <option value="CSE">CSE</option>
      <option value="ECE">ECE</option>
      <option value="IT">IT</option>
      <option value="MECH">MECH</option>
    </select>

    @for (s of filteredStudents; track s.id) {
      <div [ngClass]="{ topper: s.marks >= 90 }" [ngStyle]="{ borderLeftColor: s.marks >= 90 ? '#10b981' : '#38bdf8' }">
        {{ s.name | uppercase }} ({{ s.dept | lowercase }}) — {{ s.marks | number:'1.1-2' }} | Fee: {{ s.fee | currency:'INR' }} | {{ today | date:'mediumDate' }}
        @if (s.marks >= 90) { <span>Distinction</span> } @else { <span>Pass</span> }
        @switch (s.dept) {
          @case ('CSE') { <small>Computing</small> }
          @case ('ECE') { <small>Electronics</small> }
          @default { <small>Engineering</small> }
        }
      </div>
    }
  `
})
export class DirectivesPipesComponent {
  selectedDept = 'ALL';
  today = new Date();
  students = [
    { id: 1, name: 'Raghavendra', dept: 'CSE', marks: 92, fee: 45000 },
    { id: 2, name: 'Ram', dept: 'CSE', marks: 88, fee: 45000 },
    { id: 3, name: 'Sita', dept: 'ECE', marks: 95, fee: 42000 },
    { id: 4, name: 'Laxman', dept: 'IT', marks: 84, fee: 40000 },
    { id: 5, name: 'Roy', dept: 'MECH', marks: 79, fee: 38000 },
    { id: 6, name: 'Sunny', dept: 'ECE', marks: 91, fee: 42000 },
  ];
  get filteredStudents() {
    return this.selectedDept === 'ALL' ? this.students : this.students.filter(s => s.dept === this.selectedDept);
  }
}
