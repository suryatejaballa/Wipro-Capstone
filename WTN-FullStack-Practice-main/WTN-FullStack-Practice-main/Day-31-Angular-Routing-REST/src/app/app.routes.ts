import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: 'home', loadComponent: () => import('./pages/home.component').then(m => m.HomeComponent) },
  { path: 'students', loadComponent: () => import('./pages/students.component').then(m => m.StudentsComponent) },
  { path: 'students/:id', loadComponent: () => import('./pages/student-detail.component').then(m => m.StudentDetailComponent) },
  { path: 'add-student', loadComponent: () => import('./pages/add-student.component').then(m => m.AddStudentComponent) },
  { path: '', redirectTo: 'home', pathMatch: 'full' }
];
