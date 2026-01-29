package com.employee.entities;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "leaves")
public class Leave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;
    private String leaveType; // CL, SL, PL
    private String fromDate;
    private String toDate;
    private String status; // Pending / Approved / Rejected
}