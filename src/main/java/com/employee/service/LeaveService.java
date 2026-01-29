package com.employee.service;

import com.employee.entities.Leave;

import java.util.List;

public interface LeaveService {

    Leave save(Leave l);

    List<Leave> getAll();
}
