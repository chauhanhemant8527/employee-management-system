package com.employee.entities;

import jakarta.persistence.*;
import lombok.Data;



@Entity
@Data
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String mobile;
    private String address;
    private String department;
    private String designation;
    private Double salary;
    private String joiningDate;
    private String status; // Active / Inactive
}
