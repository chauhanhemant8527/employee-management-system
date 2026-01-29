package com.employee.service.impl;

import com.employee.entities.Leave;
import com.employee.repository.LeaveRepository;
import com.employee.service.LeaveService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveServiceImpl implements LeaveService {


    private final LeaveRepository repo;

    public LeaveServiceImpl(LeaveRepository repo) {
        this.repo = repo;
    }

    public Leave save(Leave l) {
        return repo.save(l);
    }

    public List<Leave> getAll() {
        return repo.findAll();
    }
}

