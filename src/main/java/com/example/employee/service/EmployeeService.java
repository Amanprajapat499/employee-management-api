package com.example.employee.service;

import com.example.employee.entity.Employee;
import com.example.employee.exception.ResourceNotFoundException;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public Employee create(Employee emp) {
        return repo.save(emp);
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Employee getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + id));
    }

    public Employee update(Long id, Employee emp) {
        Employee existing = getById(id);

        existing.setName(emp.getName());
        existing.setAge(emp.getAge());
        existing.setJoiningDate(emp.getJoiningDate());

        return repo.save(existing);
    }

    public void delete(Long id) {
        Employee emp = getById(id);
        repo.delete(emp);
    }
}