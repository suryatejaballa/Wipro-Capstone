import { Component } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';

@Component({
  selector: 'app-student-form',
  standalone: true,
  imports: [ReactiveFormsModule],
  template: `<form [formGroup]="form" (ngSubmit)="submit()">...</form>`
})
export class StudentFormComponent {
  form = this.fb.group({
    studentName: ['', [Validators.required, Validators.minLength(3)]],
    rollNo: ['', [Validators.required, Validators.pattern(/^\d{2}[A-Z]{2}\d{3}$/)]],
    email: ['', [Validators.required, Validators.email]],
    marks: [null as number | null, [Validators.required, Validators.min(0), Validators.max(100)]],
  });
  constructor(private fb: FormBuilder) {}
  submit() { if (this.form.valid) console.log('Submitting to REST API:', this.form.value); }
}
