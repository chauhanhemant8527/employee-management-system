package com.employee.service;

import com.employee.entities.Payroll;

import java.util.List;

public interface PayrollService {

    Payroll save(Payroll p);

    List<Payroll> getAll();
}
