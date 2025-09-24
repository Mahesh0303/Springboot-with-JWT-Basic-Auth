package com.example.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee.dto.Employee;
import com.example.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	private final EmployeeRepository employeeRepository;
	@Autowired
	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository=employeeRepository;
	}

	public List<Employee> getAll(String name, String role){
		return employeeRepository.findByNameAndRole(name, role);
	}

	public Employee create(Employee employee) {
		Employee e= employeeRepository.save(employee);
		
		return e;
	}
	public Employee getById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    public void deleteById(Long id) {
        employeeRepository.deleteById(id);
    }
}
