import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { CandidateService } from '../../services/candidate.service';
import { JobRequestService } from '../../services/job-request.service';
import { Candidate } from '../../models/candidate.model';
import { JobRequest } from '../../models/job-request.model';

@Component({
  selector: 'app-candidate-management',
  template: `
    <div class="candidate-management">
      <div class="header">
        <button (click)="goBack()" class="back-btn">← Back to Dashboard</button>
        <h2>Candidate Management</h2>
      </div>
      
      <div *ngIf="jobRequest" class="job-details">
        <h3>Job Request: {{ jobRequest.title }}</h3>
        <p><strong>Project:</strong> {{ jobRequest.projectName }}</p>
        <p><strong>Required Skills:</strong> 
          {{ jobRequest.primarySkillRequired }}
          <span *ngIf="jobRequest.secondarySkillRequired">, {{ jobRequest.secondarySkillRequired }}</span>
          <span *ngIf="jobRequest.tertiarySkillRequired">, {{ jobRequest.tertiarySkillRequired }}</span>
        </p>
        <p><strong>Experience Required:</strong> {{ jobRequest.experience }} years</p>
        <p><strong>Number of Openings:</strong> {{ jobRequest.numberOfOpenings }}</p>
      </div>
      
      <div class="filters">
        <label>
          <input type="checkbox" [(ngModel)]="showSkillsMatched" (change)="applyFilters()">
          Show only candidates with matching skills
        </label>
        <button (click)="loadAllCandidates()" class="refresh-btn">Refresh</button>
      </div>
      
      <div class="candidates-section">
        <h4>Candidates ({{ filteredCandidates.length }})</h4>
        
        <div *ngIf="filteredCandidates.length === 0" class="no-candidates">
          <p>No candidates found for this job request.</p>
        </div>
        
        <div *ngIf="filteredCandidates.length > 0" class="candidates-list">
          <div class="candidate-header">
            <input type="checkbox" (change)="selectAllCandidates($event)" [checked]="allSelected">
            <span>Select All</span>
          </div>
          
          <div *ngFor="let candidate of filteredCandidates" class="candidate-item" 
               [class.skills-matched]="hasMatchingSkills(candidate)">
            <div class="candidate-checkbox">
              <input type="checkbox" 
                     [(ngModel)]="candidate.selected" 
                     (change)="updateSelectedCandidates()">
            </div>
            
            <div class="candidate-info">
              <h5>{{ candidate.name }}</h5>
              <p><strong>Email:</strong> {{ candidate.email }}</p>
              <p><strong>Skills:</strong> 
                {{ candidate.primarySkill }}
                <span *ngIf="candidate.secondarySkill">, {{ candidate.secondarySkill }}</span>
                <span *ngIf="candidate.tertiarySkill">, {{ candidate.tertiarySkill }}</span>
              </p>
              <p><strong>Experience:</strong> {{ candidate.experience }} years</p>
              <p><strong>Status:</strong> 
                <span class="status" [class]="'status-' + candidate.status.toLowerCase()">
                  {{ candidate.status }}
                </span>
              </p>
              <p *ngIf="candidate.isInternal === 'TRUE'"><strong>Internal Candidate</strong></p>
            </div>
            
            <div class="skill-match-indicator" *ngIf="hasMatchingSkills(candidate)">
              ✓ Skills Match
            </div>
          </div>
        </div>
        
        <div *ngIf="selectedCandidates.length > 0" class="actions">
          <h4>Actions for Selected Candidates ({{ selectedCandidates.length }})</h4>
          <button (click)="updateStatus('Interviewing')" class="action-btn interview-btn">
            Set to Interviewing
          </button>
          <button (click)="updateStatus('Selected')" class="action-btn select-btn">
            Select Candidates
          </button>
          <button (click)="updateStatus('Rejected')" class="action-btn reject-btn">
            Reject Candidates
          </button>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .candidate-management {
      max-width: 1200px;
      margin: 0 auto;
      padding: 1rem;
    }
    
    .header {
      display: flex;
      align-items: center;
      gap: 1rem;
      margin-bottom: 1rem;
    }
    
    .back-btn {
      background-color: #95a5a6;
      color: white;
      border: none;
      padding: 0.5rem 1rem;
      border-radius: 4px;
      cursor: pointer;
    }
    
    .back-btn:hover {
      background-color: #7f8c8d;
    }
    
    .job-details {
      background: #f8f9fa;
      border: 1px solid #dee2e6;
      border-radius: 8px;
      padding: 1rem;
      margin-bottom: 1rem;
    }
    
    .job-details h3 {
      margin: 0 0 0.5rem 0;
      color: #2c3e50;
    }
    
    .filters {
      display: flex;
      align-items: center;
      gap: 1rem;
      margin-bottom: 1rem;
      padding: 1rem;
      background: #f8f9fa;
      border-radius: 4px;
    }
    
    .refresh-btn {
      background-color: #17a2b8;
      color: white;
      border: none;
      padding: 0.5rem 1rem;
      border-radius: 4px;
      cursor: pointer;
    }
    
    .refresh-btn:hover {
      background-color: #138496;
    }
    
    .candidates-section {
      margin-top: 1rem;
    }
    
    .no-candidates {
      text-align: center;
      padding: 2rem;
      color: #6c757d;
    }
    
    .candidate-header {
      display: flex;
      align-items: center;
      gap: 0.5rem;
      margin-bottom: 1rem;
      font-weight: bold;
    }
    
    .candidate-item {
      border: 1px solid #dee2e6;
      border-radius: 4px;
      margin: 0.5rem 0;
      padding: 1rem;
      background: white;
      display: flex;
      align-items: flex-start;
      gap: 1rem;
    }
    
    .candidate-item.skills-matched {
      border-left: 4px solid #28a745;
      background-color: #f8fff9;
    }
    
    .candidate-checkbox {
      padding-top: 0.5rem;
    }
    
    .candidate-info {
      flex: 1;
    }
    
    .candidate-info h5 {
      margin: 0 0 0.5rem 0;
      color: #2c3e50;
    }
    
    .candidate-info p {
      margin: 0.25rem 0;
      font-size: 0.9rem;
    }
    
    .status {
      padding: 0.2rem 0.5rem;
      border-radius: 4px;
      font-size: 0.8rem;
      font-weight: bold;
    }
    
    .status-applied {
      background-color: #ffc107;
      color: #212529;
    }
    
    .status-interviewing {
      background-color: #17a2b8;
      color: white;
    }
    
    .status-selected {
      background-color: #28a745;
      color: white;
    }
    
    .status-rejected {
      background-color: #dc3545;
      color: white;
    }
    
    .skill-match-indicator {
      background-color: #28a745;
      color: white;
      padding: 0.5rem;
      border-radius: 4px;
      font-size: 0.8rem;
      white-space: nowrap;
    }
    
    .actions {
      margin-top: 2rem;
      padding: 1rem;
      background: #f8f9fa;
      border-radius: 8px;
    }
    
    .actions h4 {
      margin: 0 0 1rem 0;
    }
    
    .action-btn {
      margin-right: 1rem;
      padding: 0.7rem 1.2rem;
      border: none;
      border-radius: 4px;
      cursor: pointer;
      font-weight: bold;
    }
    
    .interview-btn {
      background-color: #17a2b8;
      color: white;
    }
    
    .interview-btn:hover {
      background-color: #138496;
    }
    
    .select-btn {
      background-color: #28a745;
      color: white;
    }
    
    .select-btn:hover {
      background-color: #218838;
    }
    
    .reject-btn {
      background-color: #dc3545;
      color: white;
    }
    
    .reject-btn:hover {
      background-color: #c82333;
    }
  `]
})
export class CandidateManagementComponent implements OnInit {
  jobRequestId: string = '';
  jobRequest: JobRequest | null = null;
  allCandidates: Candidate[] = [];
  filteredCandidates: any[] = [];
  selectedCandidates: any[] = [];
  showSkillsMatched: boolean = false;
  allSelected: boolean = false;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private candidateService: CandidateService,
    private jobRequestService: JobRequestService
  ) { }

  ngOnInit(): void {
    this.route.params.subscribe(params => {
      this.jobRequestId = params['jobRequestId'];
      this.loadJobRequest();
      this.loadAllCandidates();
    });
  }

  loadJobRequest(): void {
    this.jobRequestService.getJobRequestById(this.jobRequestId).subscribe(
      (jobRequest) => {
        this.jobRequest = jobRequest;
      },
      (error) => {
        console.error('Error loading job request:', error);
      }
    );
  }

  loadAllCandidates(): void {
    this.candidateService.getCandidatesByJobRequest(this.jobRequestId).subscribe(
      (candidates) => {
        this.allCandidates = candidates;
        this.applyFilters();
      },
      (error) => {
        console.error('Error loading candidates:', error);
      }
    );
  }

  applyFilters(): void {
    if (this.showSkillsMatched && this.jobRequest) {
      this.candidateService.getFilteredCandidates(this.jobRequestId, true).subscribe(
        (candidates) => {
          this.filteredCandidates = candidates.map(c => ({ ...c, selected: false }));
          this.updateSelectedCandidates();
        },
        (error) => {
          console.error('Error loading filtered candidates:', error);
        }
      );
    } else {
      this.filteredCandidates = this.allCandidates.map(c => ({ ...c, selected: false }));
      this.updateSelectedCandidates();
    }
  }

  hasMatchingSkills(candidate: Candidate): boolean {
    if (!this.jobRequest) return false;
    
    const requiredSkills = [
      this.jobRequest.primarySkillRequired,
      this.jobRequest.secondarySkillRequired,
      this.jobRequest.tertiarySkillRequired
    ].filter(skill => skill && skill.trim() !== '');
    
    const candidateSkills = [
      candidate.primarySkill,
      candidate.secondarySkill,
      candidate.tertiarySkill
    ].filter(skill => skill && skill.trim() !== '');
    
    return candidateSkills.some(skill => requiredSkills.includes(skill));
  }

  selectAllCandidates(event: any): void {
    const checked = event.target.checked;
    this.filteredCandidates.forEach(candidate => {
      candidate.selected = checked;
    });
    this.updateSelectedCandidates();
  }

  updateSelectedCandidates(): void {
    this.selectedCandidates = this.filteredCandidates.filter(c => c.selected);
    this.allSelected = this.filteredCandidates.length > 0 && 
                     this.selectedCandidates.length === this.filteredCandidates.length;
  }

  updateStatus(status: string): void {
    if (this.selectedCandidates.length === 0) {
      alert('Please select at least one candidate.');
      return;
    }

    const candidateIds = this.selectedCandidates.map(c => c.candidateId);
    
    this.candidateService.updateCandidateStatus(candidateIds, status).subscribe(
      (response) => {
        alert(`Successfully updated ${candidateIds.length} candidate(s) to ${status} status.`);
        this.loadAllCandidates(); // Refresh the list
      },
      (error) => {
        console.error('Error updating candidate status:', error);
        alert('Error updating candidate status. Please try again.');
      }
    );
  }

  goBack(): void {
    this.router.navigate(['/hr-dashboard']);
  }
}