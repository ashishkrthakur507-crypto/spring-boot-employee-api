package com.ashish.service;

import com.ashish.entity.Employee;

public interface IEmployeeService {

	public String saveEmployee(Employee employee);
	public String updateEmployee(Integer eid,Employee employee);
	public Employee getEmployeeDetails(Integer eid);
	public String deleteEmployeeDetials(Integer eid);
	
}
