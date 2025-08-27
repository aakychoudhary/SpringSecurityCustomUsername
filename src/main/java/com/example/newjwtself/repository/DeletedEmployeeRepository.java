package com.example.newjwtself.repository;

import com.example.newjwtself.entity.DeletedEmployee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeletedEmployeeRepository extends JpaRepository<DeletedEmployee, Long> {
}
