package com.employee.controller;


import com.employee.entities.Payroll;
import com.employee.service.PayrollService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payroll")
@CrossOrigin("*")
public class PayrollController {

    private final PayrollService service;

    public PayrollController(PayrollService service) {
        this.service = service;
    }

    @PostMapping
    public Payroll add(@RequestBody Payroll p) {
        return service.save(p);
    }

    @GetMapping
    public List<Payroll> all() {
        return service.getAll();
    }
}