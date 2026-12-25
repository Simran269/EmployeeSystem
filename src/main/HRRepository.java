package com.lamrin.EmployeeSystem.repository;

import com.lamrin.EmployeeSystem.entity.HR;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HRRepository extends JpaRepository<HR, Integer> {
}
