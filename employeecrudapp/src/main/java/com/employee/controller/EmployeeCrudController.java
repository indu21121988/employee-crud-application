package com.employee.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.dto.EmployeeCrudDto;
import com.employee.repository.EmployeeCrudRepository;
import com.employee.service.EmployeeCrudService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeCrudController {
	
	private final EmployeeCrudService employeeCrudService;
	
	public EmployeeCrudController(EmployeeCrudService employeeCrudService) {
		this.employeeCrudService = employeeCrudService;
	}

	/**
	 * This method is used to Create new employee
	 * 
	 * @param employeeCrudDto employee detail needed to create
	 * @return employee id of newly created employee
	 */
	@PostMapping("/create")
	public ResponseEntity<Long> createEmployee(@Valid @RequestBody EmployeeCrudDto createEmpDetail) {
		 Long employeeId = employeeCrudService.createEmployee(createEmpDetail);
		 return ResponseEntity.status(HttpStatus.CREATED).body(employeeId);
	}
	
	
	/**
	 * This method is used to update existing employee using employee id
	 * 
	 * @param empId employee id
	 * @param updateEmpDetail employee detail needed to update
	 * @return employee id of updated employee if employee not found then will throw exception employee not found from service layer
	 */
	@PutMapping("/update/{empId}/")
	public ResponseEntity<Long> updateEmployee(@PathVariable Long empId, @RequestBody EmployeeCrudDto updateEmpDetail) {
		EmployeeCrudDto employeeCrudDto = employeeCrudService.updateEmployee(empId, updateEmpDetail);
		return ResponseEntity.ok(employeeCrudDto.getEmpId());
	}
	
	/**
	 * This method is used to get employee detail by employee id
	 * 
	 * @param empId employee id
	 * @return employee detail if employee not found then will throw exception employee not found from service layer
	 */
	@GetMapping("/{empId}")
	public ResponseEntity<EmployeeCrudDto> getEmployeeById(@PathVariable Long empId) {
		EmployeeCrudDto employeeCrudDto = employeeCrudService.getEmployeeById(empId);
		return ResponseEntity.ok(employeeCrudDto);
	}
	
	/**
	 * This method is used to delete existing employee
	 * 
	 * @param empId employee id
	 * @return deletion success or not message if employee not found then will throw exception employee not found from service layer
	 */
	@DeleteMapping("/{empId}")
	public ResponseEntity<Map<String, String>> deleteEmployeeById(@PathVariable Long empId) {
		employeeCrudService.deleteEmployeeById(empId);
		return ResponseEntity.ok(Map.of("message", "Employee deleted succesfully"));
	}	
}
