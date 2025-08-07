import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { JobRequest } from '../models/job-request.model';

@Injectable({
  providedIn: 'root'
})
export class JobRequestService {
  private baseUrl = 'http://localhost:8080/api/job-requests';

  constructor(private http: HttpClient) { }

  getAllJobTitles(): Observable<string[]> {
    return this.http.get<string[]>(`${this.baseUrl}/titles`);
  }

  getJobRequestsByTitle(title: string): Observable<JobRequest[]> {
    return this.http.get<JobRequest[]>(`${this.baseUrl}/by-title/${title}`);
  }

  getJobRequestById(requestId: string): Observable<JobRequest> {
    return this.http.get<JobRequest>(`${this.baseUrl}/${requestId}`);
  }
}