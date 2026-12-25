package com.lamrin.EmployeeSystem.repository;

import com.lamrin.EmployeeSystem.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
