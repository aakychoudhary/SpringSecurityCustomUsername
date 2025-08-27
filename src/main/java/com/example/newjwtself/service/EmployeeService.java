package com.example.newjwtself.service;

import com.example.newjwtself.dto.EmployeeRequest;
import com.example.newjwtself.entity.Employee;
import com.example.newjwtself.entity.EmployeeCredentials;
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
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
            return "Employee deleted successfully";
        } else {
            return "Employee not found";
        }
    }
}
