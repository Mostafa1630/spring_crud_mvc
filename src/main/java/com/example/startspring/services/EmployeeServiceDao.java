package com.example.startspring.services;

import com.example.startspring.entity.Employee;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EmployeeServiceDao {
    List<Employee> findAll();
    Employee findById(int theId);
    Employee save(Employee theEmployee);
    void deleteById(int theId);
    Page<Employee> findPaginated(int pageNo, int pageSize);
}
