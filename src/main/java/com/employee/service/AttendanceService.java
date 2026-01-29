package com.employee.service;

import com.employee.entities.Attendance;

import java.util.List;

public interface AttendanceService {

    Attendance save(Attendance a);

    List<Attendance> getAll();
}
