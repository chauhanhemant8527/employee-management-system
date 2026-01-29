package com.employee.service.impl;

import com.employee.entities.Department;
import com.employee.repository.DepartmentRepository;
import com.employee.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl  implements DepartmentService {

    private final DepartmentRepository repo;

    public DepartmentServiceImpl(DepartmentRepository repo) {
        this.repo = repo; }

    @Override
    public Department save(Department d) {
        return repo.save(d); }

    @Override
    public List<Department> getAll() {
        return repo.findAll(); }
}
