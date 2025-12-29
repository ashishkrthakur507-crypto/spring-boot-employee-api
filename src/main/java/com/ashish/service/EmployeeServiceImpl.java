package com.ashish.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashish.entity.Employee;
import com.ashish.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements IEmployeeService{

	@Autowired
	private EmployeeRepository empRepo;
	
	
	@Override
	public String saveEmployee(Employee employee) {
		Employee employeeDetails = empRepo.save(employee);
		return "Employee Saved with id :"+employeeDetails.getEid();
	}

	@Override
	public String updateEmployee(Integer eid,Employee employee) {
		Employee employeeDetails = empRepo.findById(eid).get();
		employeeDetails.setEname(employee.getEname());
		employeeDetails.setEcompany(employee.getEcompany());
		employeeDetails.setEsal(employee.getEsal());
		Employee employee2 = empRepo.save(employeeDetails);
		return employee2.getEid()+" Id Employee are updated successfully...";
	}

	@Override
	public Employee getEmployeeDetails(Integer eid) {
		Employee employee = empRepo.findById(eid).get();
		return employee;
	}

	@Override
	public String deleteEmployeeDetials(Integer eid) {
		empRepo.deleteById(eid);
		
		return eid+" Employee id deleted successfully...";
	}

}
