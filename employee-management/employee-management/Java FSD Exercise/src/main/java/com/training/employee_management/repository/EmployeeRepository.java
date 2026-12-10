package com.training.employee_management.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.training.employee_management.model.Employee;

public interface EmployeeRepository extends MongoRepository<Employee, Integer> {
    Optional<Employee> findByEmailIgnoreCase(String email);
    Optional<Employee> findByMobileNumber(String mobileNumber);
    List<Employee> findByDepartment(String department);
    List<Employee> findByEmploymentType(String employmentType);
}
