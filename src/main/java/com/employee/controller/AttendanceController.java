package com.employee.controller;


import com.employee.entities.Attendance;
import com.employee.service.AttendanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin("*")
public class AttendanceController {

    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @PostMapping
    public Attendance mark(@RequestBody Attendance a) {
        return service.save(a);
    }

    @GetMapping
    public List<Attendance> all() {
        return service.getAll();
    }
}