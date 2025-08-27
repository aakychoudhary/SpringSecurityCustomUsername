package com.example.newjwtself.repository;

import com.example.newjwtself.entity.EmployeeCredentials;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmployeeCredentialsRepository extends JpaRepository<EmployeeCredentials, Long> {
    Optional<EmployeeCredentials> findByEmployeeEmail(String email);
}
