package com.employee.repository;

import com.employee.entities.Attendance;
import com.employee.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

}