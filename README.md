# HRMS - Human Resource Management System

This is a full-stack HRMS application built with Spring Boot backend and Angular frontend, designed for HR personnel to manage candidates and recruitment processes.

## Features

- **HR Dashboard**: View and manage job requests by title
- **Candidate Management**: 
  - View candidates for specific job requests
  - Filter candidates based on skill matching
  - Update candidate status (Applied, Interviewing, Selected, Rejected)
  - Bulk operations on multiple candidates
- **Skill-based Filtering**: Automatically match candidate skills with job requirements
- **Oracle Database Integration**: Complete database schema with sample data

## Technology Stack

### Backend
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Oracle Database**
- **Maven**

### Frontend
- **Angular 17**
- **TypeScript**
- **HTTP Client for API communication**

## Database Schema

The application uses Oracle database with the following tables:
- `employees` - Employee information
- `projects` - Project details
- `job_requests` - Job requirements and openings
- `candidates` - Candidate applications
- `interviews` - Interview records
- `assessments` - Assessment results
- `documents` - Document management

## Setup Instructions

### Prerequisites
- Java 17 or higher
- Node.js 18 or higher
- Oracle Database (XE or higher)
- Maven 3.6+
- Angular CLI (`npm install -g @angular/cli`)

### Database Setup

1. Create an Oracle database user (e.g., `hr` with password `hr`)
2. Run the SQL script provided in your user query to create tables and insert sample data
3. Update `src/main/resources/application.properties` with your database connection details

### Backend Setup

1. **Navigate to the project root directory**
   ```bash
   cd /path/to/project
   ```

2. **Install dependencies and build**
   ```bash
   mvn clean install
   ```

3. **Run the Spring Boot application**
   ```bash
   mvn spring-boot:run
   ```

   The backend will start on `http://localhost:8080`

### Frontend Setup

1. **Navigate to the frontend directory**
   ```bash
   cd frontend
   ```

2. **Install dependencies**
   ```bash
   npm install
   ```

3. **Start the Angular development server**
   ```bash
   ng serve
   ```

   The frontend will start on `http://localhost:4200`

## Usage

### HR Dashboard
1. Access the application at `http://localhost:4200`
2. You'll see the HR Dashboard with three main sections
3. In the "Candidate Management" section, select a job title from the dropdown
4. Available job requests for that title will be displayed
5. Click "View Candidates" to see applicants for a specific job request

### Candidate Management
1. After selecting a job request, you'll see all candidates who applied
2. Use the checkbox "Show only candidates with matching skills" to filter candidates
3. Candidates with matching skills will be highlighted with a green border
4. Select candidates using checkboxes and use bulk actions to:
   - Set status to "Interviewing" (to send to interviewer)
   - Select candidates
   - Reject candidates

### API Endpoints

The backend provides the following REST APIs:

#### Job Requests
- `GET /api/job-requests/titles` - Get all approved job titles
- `GET /api/job-requests/by-title/{title}` - Get job requests by title
- `GET /api/job-requests/{requestId}` - Get specific job request

#### Candidates
- `GET /api/candidates/job-request/{jobRequestId}` - Get all candidates for a job request
- `GET /api/candidates/job-request/{jobRequestId}/filtered?skillsMatched=true` - Get filtered candidates
- `PUT /api/candidates/status` - Update candidate status

## Project Structure

```
/
├── src/main/java/com/mindgate/main/
│   ├── HrmsApplication.java              # Main application class
│   ├── controller/                       # REST controllers
│   │   ├── CandidateController.java
│   │   └── JobRequestController.java
│   ├── domain/                          # JPA entities
│   │   ├── Employee.java
│   │   ├── Project.java
│   │   ├── JobRequest.java
│   │   ├── Candidate.java
│   │   ├── Interview.java
│   │   ├── Assessment.java
│   │   └── Document.java
│   ├── dto/                             # Data Transfer Objects
│   │   ├── CandidateDTO.java
│   │   ├── JobRequestDTO.java
│   │   └── UpdateCandidateStatusRequest.java
│   ├── repository/                      # Data access layer
│   │   ├── CandidateRepository.java
│   │   ├── JobRequestRepository.java
│   │   └── EmployeeRepository.java
│   └── service/                         # Business logic layer
│       ├── CandidateService.java
│       └── JobRequestService.java
├── src/main/resources/
│   └── application.properties           # Database configuration
├── frontend/
│   ├── src/app/
│   │   ├── components/
│   │   │   ├── hr-dashboard/
│   │   │   └── candidate-management/
│   │   ├── models/
│   │   │   ├── candidate.model.ts
│   │   │   └── job-request.model.ts
│   │   ├── services/
│   │   │   ├── candidate.service.ts
│   │   │   └── job-request.service.ts
│   │   ├── app.component.ts
│   │   └── app.module.ts
│   ├── package.json
│   └── angular.json
└── pom.xml                              # Maven configuration
```

## Key Features Implemented

1. **Skill-based Candidate Filtering**: 
   - Compares candidate skills (primary, secondary, tertiary) with job requirements
   - Visual indicators for matching candidates
   - Filter toggle to show only matching candidates

2. **Bulk Candidate Management**:
   - Select multiple candidates
   - Update status in bulk
   - Send candidates to interviewing stage

3. **Responsive UI**:
   - Clean, professional interface
   - Mobile-friendly design
   - Real-time updates

4. **RESTful API Design**:
   - Proper HTTP methods and status codes
   - JSON data exchange
   - CORS enabled for frontend communication

## Sample Data

The database includes sample data for:
- 7 employees (TLs, PMs, HR, Interviewer)
- 5 projects
- 5 job requests with different skill requirements
- 5 candidates with various skills and experience levels
- Interview and assessment records

## Future Enhancements

- Authentication and authorization
- Email notifications for status changes
- Document upload functionality
- Advanced search and filtering
- Reporting and analytics
- Interview scheduling
- Employee onboarding workflow

## Troubleshooting

### Common Issues

1. **Database Connection Error**:
   - Check Oracle database is running
   - Verify connection details in `application.properties`
   - Ensure the database user has proper permissions

2. **CORS Errors**:
   - Ensure backend is running on port 8080
   - Check CORS configuration in controllers

3. **Angular Build Issues**:
   - Clear node_modules: `rm -rf node_modules && npm install`
   - Check Node.js version compatibility

4. **API Not Found**:
   - Verify backend is running
   - Check API URLs in Angular services

## Support

For issues or questions, please check the console logs in both frontend (browser developer tools) and backend (application logs) for detailed error messages.