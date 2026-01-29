package com.employee.service;

import com.employee.entities.Employee;

import java.util.List;
public interface EmployeeService {

    Employee save(Employee e);
    List<Employee> getAll();
    void delete(Long id); }