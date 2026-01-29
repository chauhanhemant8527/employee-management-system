package com.employee.controller;

import com.employee.entities.Department;
import com.employee.repository.DepartmentRepository;
import com.employee.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@CrossOrigin("*")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @PostMapping
    public Department add(@RequestBody Department d) {
        return service.save(d);
    }

    @GetMapping
    public List<Department> all() {
        return service.getAll();
    }
}