package com.mindgate.main.repository;

import com.mindgate.main.domain.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String> {
    
    List<Employee> findByRole(String role);
    
    Employee findByEmail(String email);
}