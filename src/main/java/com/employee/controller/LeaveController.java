package com.employee.controller;


import com.employee.entities.Leave;
import com.employee.service.LeaveService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@CrossOrigin("*")
public class LeaveController {

    private final LeaveService service;

    public LeaveController(LeaveService service) {
        this.service = service;
    }

    @PostMapping
    public Leave apply(@RequestBody Leave l) {
        return service.save(l);
    }

    @GetMapping
    public List<Leave> all() {
        return service.getAll();
    }
}