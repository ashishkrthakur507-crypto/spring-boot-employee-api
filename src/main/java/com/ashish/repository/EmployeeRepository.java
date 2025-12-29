package com.ashish.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashish.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

}
