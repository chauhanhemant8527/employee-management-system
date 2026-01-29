package com.employee.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "payroll")
public class Payroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;
    private Double basicSalary;
    private Double deductions;
    private Double bonus;
    private String month;
}