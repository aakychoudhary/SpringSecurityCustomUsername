package com.example.newjwtself.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "deleted_employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeletedEmployee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String email;
    private String role;

    private LocalDateTime deletedAt;
}
