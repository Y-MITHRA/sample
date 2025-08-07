package com.mindgate.main.domain;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "projects")
public class Project {
    
    @Id
    @Column(name = "project_id")
    private String projectId;
    
    @Column(name = "project_name", nullable = false, length = 100)
    private String projectName;
    
    @Column(name = "project_desc", length = 255)
    private String projectDesc;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tl_id", nullable = false)
    private Employee teamLead;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pm_id", nullable = false)
    private Employee projectManager;
    
    @Column(name = "total_budget")
    private Double totalBudget;
    
    @Column(name = "hr_expense_budget")
    private Double hrExpenseBudget;
    
    @Column(name = "salary_budget")
    private Double salaryBudget;
    
    @Column(name = "used_budget")
    private Double usedBudget = 0.0;
    
    @OneToMany(mappedBy = "project", fetch = FetchType.LAZY)
    private List<Employee> employees;
    
    @OneToMany(mappedBy = "project", fetch = FetchType.LAZY)
    private List<JobRequest> jobRequests;
    
    // Constructors
    public Project() {}
    
    public Project(String projectId, String projectName, String projectDesc, 
                  Employee teamLead, Employee projectManager, Double totalBudget, 
                  Double hrExpenseBudget, Double salaryBudget, Double usedBudget) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.projectDesc = projectDesc;
        this.teamLead = teamLead;
        this.projectManager = projectManager;
        this.totalBudget = totalBudget;
        this.hrExpenseBudget = hrExpenseBudget;
        this.salaryBudget = salaryBudget;
        this.usedBudget = usedBudget;
    }
    
    // Getters and Setters
    public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }
    
    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
    
    public String getProjectDesc() { return projectDesc; }
    public void setProjectDesc(String projectDesc) { this.projectDesc = projectDesc; }
    
    public Employee getTeamLead() { return teamLead; }
    public void setTeamLead(Employee teamLead) { this.teamLead = teamLead; }
    
    public Employee getProjectManager() { return projectManager; }
    public void setProjectManager(Employee projectManager) { this.projectManager = projectManager; }
    
    public Double getTotalBudget() { return totalBudget; }
    public void setTotalBudget(Double totalBudget) { this.totalBudget = totalBudget; }
    
    public Double getHrExpenseBudget() { return hrExpenseBudget; }
    public void setHrExpenseBudget(Double hrExpenseBudget) { this.hrExpenseBudget = hrExpenseBudget; }
    
    public Double getSalaryBudget() { return salaryBudget; }
    public void setSalaryBudget(Double salaryBudget) { this.salaryBudget = salaryBudget; }
    
    public Double getUsedBudget() { return usedBudget; }
    public void setUsedBudget(Double usedBudget) { this.usedBudget = usedBudget; }
    
    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
    
    public List<JobRequest> getJobRequests() { return jobRequests; }
    public void setJobRequests(List<JobRequest> jobRequests) { this.jobRequests = jobRequests; }
}