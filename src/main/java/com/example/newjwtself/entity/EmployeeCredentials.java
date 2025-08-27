package com.example.newjwtself.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "employee_credentials")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeCredentials {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String password;

    private String role;
    @OneToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;
}
