package com.example.databaseChack;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>
{
	List<Employee> findByName(String name);
    // Add custom query methods if needed
	
}