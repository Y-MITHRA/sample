import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  template: `
    <div class="app-container">
      <header>
        <h1>HRMS - Human Resource Management System</h1>
      </header>
      <main>
        <router-outlet></router-outlet>
      </main>
    </div>
  `,
  styles: [`
    .app-container {
      min-height: 100vh;
      font-family: Arial, sans-serif;
    }
    
    header {
      background-color: #2c3e50;
      color: white;
      padding: 1rem;
      text-align: center;
    }
    
    header h1 {
      margin: 0;
    }
    
    main {
      padding: 2rem;
    }
  `]
})
export class AppComponent {
  title = 'HRMS Frontend';
}