package com.employee.service.impl;

import com.employee.entities.Payroll;
import com.employee.repository.PayrollRepository;
import com.employee.service.PayrollService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PayrollServiceImpl implements PayrollService {


    private final PayrollRepository repo;

    public PayrollServiceImpl(PayrollRepository repo) {
        this.repo = repo;
    }

    public Payroll save(Payroll p) {
        return repo.save(p);
    }

    public List<Payroll> getAll() {
        return repo.findAll();
    }
}

