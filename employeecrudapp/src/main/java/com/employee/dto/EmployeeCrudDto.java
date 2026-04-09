package com.employee.dto;

import jakarta.validation.constraints.NotBlank;

public class EmployeeCrudDto {
	
	private Long empId;

	@NotBlank(message = "Employee name is mandatory")
	private String empName;
	
	@NotBlank(message = "Employee salary is mandatory")
	private Long salary;
	
	@NotBlank(message = "Employee role is mandatory")
	private Long role;

	public Long getEmpId() {
		return empId;
	}

	public void setEmpId(Long empId) {
		this.empId = empId;
	}

	public EmployeeCrudDto(Long empId, @NotBlank(message = "Employee name is mandatory") String empName,
			@NotBlank(message = "Employee salary is mandatory") Long salary,
			@NotBlank(message = "Employee role is mandatory") Long role) {
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
		this.role = role;
	}
	
	public EmployeeCrudDto(Long empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public Long getSalary() {
		return salary;
	}

	public void setSalary(Long salary) {
		this.salary = salary;
	}

	public Long getRole() {
		return role;
	}

	public void setRole(Long role) {
		this.role = role;
	}
	

	@Override
	public String toString() {
		return "EmployeeCrudDto [empName=" + empName + ", salary=" + salary + ", role=" + role + "]";
	}
	
	

}
