import { Component } from '@angular/core';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatTableModule } from '@angular/material/table';
import { MatPaginatorModule } from '@angular/material/paginator';
import { MatSortModule } from '@angular/material/sort';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatDialogModule } from '@angular/material/dialog';

@Component({
  selector: 'app-material-dashboard',
  standalone: true,
  imports: [
    MatToolbarModule, MatSidenavModule, MatTableModule,
    MatPaginatorModule, MatSortModule, MatFormFieldModule,
    MatInputModule, MatButtonModule, MatDialogModule
  ],
  template: `
    <mat-toolbar color="primary">Student Management Dashboard</mat-toolbar>
    <mat-sidenav-container>
      <mat-sidenav mode="side" opened>Dashboard | Students | Courses | Marks</mat-sidenav>
      <mat-sidenav-content>
        <mat-form-field><mat-label>Search</mat-label><input matInput /></mat-form-field>
        <table mat-table [dataSource]="students" matSort></table>
        <mat-paginator [pageSize]="5"></mat-paginator>
      </mat-sidenav-content>
    </mat-sidenav-container>
  `
})
export class MaterialDashboardComponent {
  displayedColumns = ['id', 'name', 'department', 'email', 'marks', 'actions'];
  students = [
    { id: 1, name: 'Raghavendra', department: 'CSE', email: 'raghavendra@example.edu', marks: 92 },
    { id: 2, name: 'Ram', department: 'CSE', email: 'ram@example.edu', marks: 88 },
    { id: 3, name: 'Sita', department: 'ECE', email: 'sita@example.edu', marks: 95 },
    { id: 4, name: 'Laxman', department: 'IT', email: 'laxman@example.edu', marks: 84 },
    { id: 5, name: 'Roy', department: 'MECH', email: 'roy@example.edu', marks: 79 },
    { id: 6, name: 'Sunny', department: 'ECE', email: 'sunny@example.edu', marks: 91 },
  ];
}
