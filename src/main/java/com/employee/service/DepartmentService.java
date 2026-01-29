package com.employee.service;

import com.employee.entities.Department;

import java.util.List;

public interface DepartmentService {

    Department save(Department d);

    List<Department> getAll(); }