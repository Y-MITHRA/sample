package com.mindgate.main.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {
    
    @Id
    @Column(name = "employee_id")
    private String employeeId;
    
    @Column(name = "employeename", nullable = false, length = 100)
    private String employeeName;
    
    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;
    
    @Column(name = "password", nullable = false, length = 100)
    private String password;
    
    @Column(name = "role", nullable = false, length = 20)
    private String role;
    
    @Column(name = "primary_skill", length = 50)
    private String primarySkill;
    
    @Column(name = "secondary_skill", length = 50)
    private String secondarySkill;
    
    @Column(name = "tertiary_skill", length = 50)
    private String tertiarySkill;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Project project;
    
    @Column(name = "salary")
    private Double salary;
    
    @Column(name = "joining_date")
    private LocalDate joiningDate;
    
    @Column(name = "status", length = 20)
    private String status = "Active";
    
    // Constructors
    public Employee() {}
    
    public Employee(String employeeId, String employeeName, String email, String password, 
                   String role, String primarySkill, String secondarySkill, String tertiarySkill,
                   Project project, Double salary, LocalDate joiningDate, String status) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.primarySkill = primarySkill;
        this.secondarySkill = secondarySkill;
        this.tertiarySkill = tertiarySkill;
        this.project = project;
        this.salary = salary;
        this.joiningDate = joiningDate;
        this.status = status;
    }
    
    // Getters and Setters
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    
    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    public String getPrimarySkill() { return primarySkill; }
    public void setPrimarySkill(String primarySkill) { this.primarySkill = primarySkill; }
    
    public String getSecondarySkill() { return secondarySkill; }
    public void setSecondarySkill(String secondarySkill) { this.secondarySkill = secondarySkill; }
    
    public String getTertiarySkill() { return tertiarySkill; }
    public void setTertiarySkill(String tertiarySkill) { this.tertiarySkill = tertiarySkill; }
    
    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }
    
    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }
    
    public LocalDate getJoiningDate() { return joiningDate; }
    public void setJoiningDate(LocalDate joiningDate) { this.joiningDate = joiningDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}