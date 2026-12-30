import { Component, Input, OnChanges, OnDestroy, OnInit, SimpleChanges } from '@angular/core';

@Component({
  selector: 'app-lifecycle',
  standalone: true,
  template: `<div>Lifecycle active for: {{ studentName }} | Logs: {{ logs.length }}</div>`
})
export class LifecycleComponent implements OnChanges, OnInit, OnDestroy {
  @Input() studentName = 'Raghavendra';
  logs: string[] = [];

  ngOnChanges(changes: SimpleChanges) {
    this.logs.push(`ngOnChanges(): ${JSON.stringify(changes['studentName']?.currentValue)}`);
    console.log('ngOnChanges()', changes);
  }
  ngOnInit() {
    this.logs.push('ngOnInit(): loaded student records (Raghavendra, Ram, Sita, Laxman, Roy, Sunny)');
    console.log('ngOnInit()');
  }
  ngOnDestroy() {
    console.log('ngOnDestroy(): cleanup complete');
  }
}
