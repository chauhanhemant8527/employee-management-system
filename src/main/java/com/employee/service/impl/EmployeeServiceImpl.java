package com.employee.service.impl;


import com.employee.entities.Employee;
import com.employee.repository.EmployeeRepository;
import com.employee.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository repo;

    public EmployeeServiceImpl(EmployeeRepository repo) {
        this.repo = repo;
    }

    @Override
    public Employee save(Employee e) {
        return repo.save(e);
    }
    @Override
    public List<Employee> getAll() {
        return repo.findAll();
    }
    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}