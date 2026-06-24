package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo repo;

    // CREATE
    public void saveEmployee(Employee emp) {

        repo.save(emp);

       
    }

    // READ
    
    // Read only one Record
    public Employee getEmployeeById(Integer id) {
        return repo.findById(id).orElse(null);
    }
    
    // Real All the Records
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }
    
    
    

    // UPDATE
    public String updateEmployee(Employee emp) {

        repo.save(emp);

        return "Click below to Home Page";
    }

    // DELETE
    public String deleteEmployee(Integer id) {

        repo.deleteById(id);

        return "Click below to Home Page";
    }
}