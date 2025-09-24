package com.example.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.employee.dto.Employee;

@Repository
public interface EmployeeRepository  extends JpaRepository<Employee,Long>{	
	
//	select * from emp where name=:name and role=:role
	List<Employee> findByNameAndRole(String name, String role);

}

//
