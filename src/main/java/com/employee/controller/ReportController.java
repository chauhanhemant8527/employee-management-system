package com.employee.controller;

import com.employee.entities.Attendance;
import com.employee.entities.Employee;
import com.employee.repository.AttendanceRepository;
import com.employee.repository.EmployeeRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin("*")
public class ReportController {

    private final EmployeeRepository empRepo;
    private final AttendanceRepository attRepo;

    public ReportController(EmployeeRepository empRepo, AttendanceRepository attRepo) {
        this.empRepo = empRepo;
        this.attRepo = attRepo;
    }

    @GetMapping("/employees")
    public List<Employee> employeeReport() {
        return empRepo.findAll();
    }

    @GetMapping("/attendance")
    public List<Attendance> attendanceReport() {
        return attRepo.findAll();
    }
}