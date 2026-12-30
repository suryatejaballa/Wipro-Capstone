import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  standalone: true,
  template: `
    <app-header></app-header>
    <app-home></app-home>
    <app-student></app-student>
    <app-footer></app-footer>
  `
})
export class AppComponent {}
