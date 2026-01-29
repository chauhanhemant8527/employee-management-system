package com.employee.service.impl;

import com.employee.entities.Attendance;
import com.employee.repository.AttendanceRepository;
import com.employee.service.AttendanceService;
import com.employee.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository repo;

    public AttendanceServiceImpl(AttendanceRepository repo) {
        this.repo = repo;
    }

    public Attendance save(Attendance a) {
        return repo.save(a);
    }

    public List<Attendance> getAll() {
        return repo.findAll();
    }
}