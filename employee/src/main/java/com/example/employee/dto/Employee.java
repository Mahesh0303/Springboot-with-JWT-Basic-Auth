package com.example.employee.dto;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "employeedata")
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	
	private String role;
	
//	@Column(name = "department_id")
//	private Long departmentId;
//	
//	 public Employee() {}
//	    public Employee(String name, String role) {
//	        this.name = name;
//	        this.role = role;
//	    }
//	public Long getDepartmentId() {
//		return departmentId;
//	}
//	
//	public void setDepartmentId(Long departmentId ) {
//		this.departmentId=departmentId;
//	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
	
	

}
