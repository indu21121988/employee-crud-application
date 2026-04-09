package com.employee.service;

import org.springframework.stereotype.Service;
import com.employee.dto.EmployeeCrudDto;
import com.employee.entity.Employee;
import com.employee.exception.EmployeeNotFoundException;
import com.employee.repository.EmployeeCrudRepository;

@Service
public class EmployeeCrudService {
	
	private final EmployeeCrudRepository employeeCrudRepository;
	
	public EmployeeCrudService(EmployeeCrudRepository employeeCrudRepository) {
		this.employeeCrudRepository = employeeCrudRepository;
	}

	/**
	 * This method is used to create employee
	 * 
	 * @param addEmployeeDetail employee detail
	 * @return newly created employee id
	 */
	public Long createEmployee(EmployeeCrudDto addEmployeeDetail) {
		Employee employee = new Employee();
		employee.setEmpName(addEmployeeDetail.getEmpName());
		employee.setRole(addEmployeeDetail.getRole());
		employee.setSalary(addEmployeeDetail.getSalary());
		Employee empCreated = employeeCrudRepository.save(employee);
		return empCreated.getEmpId();
	}
	
	/**
	 * This method is used to update employee
	 * @param empId employee id needed to update
	 * @param upateEmployeeDetail employee detail
	 * @return updated employee detail
	 */
	public EmployeeCrudDto updateEmployee(Long empId, EmployeeCrudDto upateEmployeeDetail) {
		return employeeCrudRepository.findById(empId)
				.map(emp -> {
					emp.setEmpName(upateEmployeeDetail.getEmpName());
					emp.setRole(upateEmployeeDetail.getRole());
					emp.setSalary(upateEmployeeDetail.getSalary());
					return employeeCrudRepository.save(emp);
		})
		.map(emp -> new EmployeeCrudDto(emp.getEmpId())).orElseThrow(() -> new EmployeeNotFoundException(empId));
		
	}
	
	/**
	 * This method is used to get employee by id
	 * 
	 * @param empId employee id
	 * @return employee detail
	 */
	public EmployeeCrudDto getEmployeeById(Long empId) { 
		Employee employee = employeeCrudRepository.findById(empId)
				.orElseThrow(() -> new EmployeeNotFoundException(empId));
		
		return new EmployeeCrudDto(employee.getEmpId(),
				employee.getEmpName(),
				employee.getRole(),
				employee.getSalary());
	}
	
	/**
	 * This method is used to delete employee
	 * @param empId employee id
	 */
	public void deleteEmployeeById(Long empId) {
		boolean empExist = employeeCrudRepository.existsById(empId);
		if(!empExist) {
			throw new EmployeeNotFoundException(empId);
		}
		employeeCrudRepository.deleteById(empId);
	}
}
