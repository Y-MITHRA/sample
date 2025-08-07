import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { RouterModule, Routes } from '@angular/router';

import { AppComponent } from './app.component';
import { HrDashboardComponent } from './components/hr-dashboard/hr-dashboard.component';
import { CandidateManagementComponent } from './components/candidate-management/candidate-management.component';

const routes: Routes = [
  { path: '', redirectTo: '/hr-dashboard', pathMatch: 'full' },
  { path: 'hr-dashboard', component: HrDashboardComponent },
  { path: 'candidate-management/:jobRequestId', component: CandidateManagementComponent }
];

@NgModule({
  declarations: [
    AppComponent,
    HrDashboardComponent,
    CandidateManagementComponent
  ],
  imports: [
    BrowserModule,
    HttpClientModule,
    FormsModule,
    RouterModule.forRoot(routes)
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }