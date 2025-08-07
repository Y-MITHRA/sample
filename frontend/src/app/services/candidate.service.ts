import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Candidate } from '../models/candidate.model';

@Injectable({
  providedIn: 'root'
})
export class CandidateService {
  private baseUrl = 'http://localhost:8080/api/candidates';

  constructor(private http: HttpClient) { }

  getCandidatesByJobRequest(jobRequestId: string): Observable<Candidate[]> {
    return this.http.get<Candidate[]>(`${this.baseUrl}/job-request/${jobRequestId}`);
  }

  getFilteredCandidates(jobRequestId: string, skillsMatched: boolean): Observable<Candidate[]> {
    return this.http.get<Candidate[]>(`${this.baseUrl}/job-request/${jobRequestId}/filtered?skillsMatched=${skillsMatched}`);
  }

  updateCandidateStatus(candidateIds: string[], status: string): Observable<string> {
    const request = {
      candidateIds: candidateIds,
      status: status
    };
    return this.http.put<string>(`${this.baseUrl}/status`, request);
  }
}