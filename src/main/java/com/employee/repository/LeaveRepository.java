package com.employee.repository;

import com.employee.entities.Employee;
import com.employee.entities.Leave;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRepository extends JpaRepository<Leave, Long> {

}