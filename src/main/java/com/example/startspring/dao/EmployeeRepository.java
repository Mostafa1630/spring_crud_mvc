package com.example.startspring.dao;

import com.example.startspring.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee,Integer>, PagingAndSortingRepository<Employee, Integer> {
    // that's it ... no need to write any code LOL!
    public List<Employee> findAllByOrderByLastNameAsc();

}
