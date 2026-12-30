import { Component } from '@angular/core';

@Component({ selector: 'app-header', standalone: true, template: `<header><h1>Student Management Portal (Angular 18)</h1></header>` })
export class HeaderComponent {}

@Component({ selector: 'app-footer', standalone: true, template: `<footer>Day-25 Angular CLI — Student: Raghavendra</footer>` })
export class FooterComponent {}

@Component({ selector: 'app-home', standalone: true, template: `<section><h2>Home</h2><p>Welcome to Angular CLI standalone application.</p></section>` })
export class HomeComponent {}

@Component({ selector: 'app-student', standalone: true, template: `<section><h2>Student</h2><p>Raghavendra | CSE | raghavendra@example.edu | Marks: 92</p></section>` })
export class StudentComponent {}
