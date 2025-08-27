package com.example.newjwtself.service;

import com.example.newjwtself.dto.EmployeeRequest;
import com.example.newjwtself.entity.DeletedEmployee;
import com.example.newjwtself.entity.Employee;
import com.example.newjwtself.entity.EmployeeCredentials;
import com.example.newjwtself.repository.DeletedEmployeeRepository;
import com.example.newjwtself.repository.EmployeeCredentialsRepository;
import com.example.newjwtself.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeCredentialsRepository credentialsRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private DeletedEmployeeRepository deletedEmployeeRepository;

    public Employee saveEmployee(EmployeeRequest request) {
        // Save Employee basic info
        Employee employee = new Employee();
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        Employee savedEmployee = employeeRepository.save(employee);

        // Save credentials (password + role)
        EmployeeCredentials credentials = new EmployeeCredentials();
        credentials.setEmployee(savedEmployee);
        credentials.setPassword(passwordEncoder.encode(request.getPassword())); // encode password
        credentials.setRole(request.getRole());
        credentialsRepository.save(credentials);

        return savedEmployee;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    public String deleteEmployee(Long id) {

        Optional<Employee> employeeOpt = employeeRepository.findById(id);

        if (employeeOpt.isPresent()) {
            Employee employee = employeeOpt.get();

            // Get credentials if exist
            String role = credentialsRepository.findByEmployeeEmail(employee.getEmail())
                    .map(cred -> cred.getRole())
                    .orElse("UNKNOWN");

            // Save to deleted_employees table
            DeletedEmployee deletedEmployee = new DeletedEmployee();
            deletedEmployee.setName(employee.getName());
            deletedEmployee.setEmail(employee.getEmail());
            deletedEmployee.setRole(role);
            deletedEmployee.setDeletedAt(java.time.LocalDateTime.now());
            deletedEmployeeRepository.save(deletedEmployee);

            // Delete credentials first (to avoid foreign key constraint)
            credentialsRepository.findByEmployeeEmail(employee.getEmail())
                    .ifPresent(credentialsRepository::delete);

            // Delete employee
            employeeRepository.deleteById(id);

            return "Employee moved to deleted_employees table successfully";
        } else {
            return "Employee not found";
        }
    }
}
