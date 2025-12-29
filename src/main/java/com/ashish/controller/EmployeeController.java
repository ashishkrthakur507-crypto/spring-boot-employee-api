package com.ashish.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashish.entity.Employee;
import com.ashish.service.IEmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	public IEmployeeService employeeService;
	
	@PostMapping("/save")
	public ResponseEntity<String> saveEmployee(@RequestBody Employee employee) {
		String saveEmployee = employeeService.saveEmployee(employee);
		return new ResponseEntity<String>(saveEmployee,HttpStatus.OK);
		
	}
	@PutMapping("/update/{eid}")
	public ResponseEntity<String> updateEmployee(@PathVariable("eid") Integer eid,@RequestBody Employee employee) {
		String updateEmployee = employeeService.updateEmployee(eid, employee);
		return new ResponseEntity<String>(updateEmployee,HttpStatus.OK);
	}
	
	@GetMapping("/fetch/{eid}")
	public ResponseEntity<Employee> getEmployeeDetails(@PathVariable("eid") Integer eid) {
		Employee employeeDetails = employeeService.getEmployeeDetails(eid);
		return new ResponseEntity<Employee>(employeeDetails,HttpStatus.OK);
	}
	@DeleteMapping("/delete/{eid}")
	public ResponseEntity<String> deleteEmployeeDetials(@PathVariable("eid") Integer eid) {
		String deleteEmployeeDetials = employeeService.deleteEmployeeDetials(eid);
		return new ResponseEntity<String>(deleteEmployeeDetials,HttpStatus.OK);
	}
	
	
}
