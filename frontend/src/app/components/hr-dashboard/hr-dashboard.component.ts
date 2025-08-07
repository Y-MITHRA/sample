import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { JobRequestService } from '../../services/job-request.service';
import { JobRequest } from '../../models/job-request.model';

@Component({
  selector: 'app-hr-dashboard',
  template: `
    <div class="hr-dashboard">
      <h2>Welcome to HR Portal!</h2>
      <p>Manage candidates, employees, and recruitment processes.</p>
      
      <div class="hr-content">
        <div class="candidate-management-card">
          <h3>Candidate Management</h3>
          <p>Review and manage candidate applications.</p>
          
          <div class="job-selection">
            <label for="jobTitleSelect">Select Job Request:</label>
            <select id="jobTitleSelect" [(ngModel)]="selectedJobTitle" (change)="onJobTitleChange()">
              <option value="">-- Select a Job Title --</option>
              <option *ngFor="let title of jobTitles" [value]="title">{{ title }}</option>
            </select>
          </div>
          
          <div *ngIf="jobRequests.length > 0" class="job-requests">
            <h4>Available Job Requests for "{{ selectedJobTitle }}":</h4>
            <div class="job-request-list">
              <div *ngFor="let jobRequest of jobRequests" class="job-request-item">
                <div class="job-info">
                  <h5>{{ jobRequest.title }}</h5>
                  <p><strong>Project:</strong> {{ jobRequest.projectName }}</p>
                  <p><strong>Required Skills:</strong> 
                    {{ jobRequest.primarySkillRequired }}
                    <span *ngIf="jobRequest.secondarySkillRequired">, {{ jobRequest.secondarySkillRequired }}</span>
                    <span *ngIf="jobRequest.tertiarySkillRequired">, {{ jobRequest.tertiarySkillRequired }}</span>
                  </p>
                  <p><strong>Experience:</strong> {{ jobRequest.experience }} years</p>
                  <p><strong>Openings:</strong> {{ jobRequest.numberOfOpenings }}</p>
                </div>
                <button (click)="viewCandidates(jobRequest.requestId)" class="view-candidates-btn">
                  View Candidates
                </button>
              </div>
            </div>
          </div>
        </div>
        
        <div class="employee-management-card">
          <h3>Employee Management</h3>
          <p>Manage employee information and roles.</p>
        </div>
        
        <div class="recruitment-card">
          <h3>Recruitment Process</h3>
          <p>Track and manage recruitment workflows.</p>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .hr-dashboard {
      max-width: 1200px;
      margin: 0 auto;
    }
    
    .hr-content {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
      gap: 2rem;
      margin-top: 2rem;
    }
    
    .candidate-management-card,
    .employee-management-card,
    .recruitment-card {
      border: 1px solid #ddd;
      border-radius: 8px;
      padding: 1.5rem;
      background: #f9f9f9;
    }
    
    .job-selection {
      margin: 1rem 0;
    }
    
    .job-selection label {
      display: block;
      margin-bottom: 0.5rem;
      font-weight: bold;
    }
    
    .job-selection select {
      width: 100%;
      padding: 0.5rem;
      border: 1px solid #ccc;
      border-radius: 4px;
    }
    
    .job-requests {
      margin-top: 1rem;
    }
    
    .job-request-item {
      border: 1px solid #ccc;
      border-radius: 4px;
      margin: 0.5rem 0;
      padding: 1rem;
      background: white;
      display: flex;
      justify-content: space-between;
      align-items: center;
    }
    
    .job-info h5 {
      margin: 0 0 0.5rem 0;
      color: #2c3e50;
    }
    
    .job-info p {
      margin: 0.25rem 0;
      font-size: 0.9rem;
    }
    
    .view-candidates-btn {
      background-color: #3498db;
      color: white;
      border: none;
      padding: 0.5rem 1rem;
      border-radius: 4px;
      cursor: pointer;
    }
    
    .view-candidates-btn:hover {
      background-color: #2980b9;
    }
  `]
})
export class HrDashboardComponent implements OnInit {
  jobTitles: string[] = [];
  selectedJobTitle: string = '';
  jobRequests: JobRequest[] = [];

  constructor(
    private jobRequestService: JobRequestService,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.loadJobTitles();
  }

  loadJobTitles(): void {
    this.jobRequestService.getAllJobTitles().subscribe(
      (titles) => {
        this.jobTitles = titles;
      },
      (error) => {
        console.error('Error loading job titles:', error);
      }
    );
  }

  onJobTitleChange(): void {
    if (this.selectedJobTitle) {
      this.jobRequestService.getJobRequestsByTitle(this.selectedJobTitle).subscribe(
        (jobRequests) => {
          this.jobRequests = jobRequests;
        },
        (error) => {
          console.error('Error loading job requests:', error);
        }
      );
    } else {
      this.jobRequests = [];
    }
  }

  viewCandidates(jobRequestId: string): void {
    this.router.navigate(['/candidate-management', jobRequestId]);
  }
}