package com.employee.service;

import java.util.List;

import com.employee.exception.EmployeeNotFound;
import com.employee.model.Employee;

public interface EmployeeService {
	public abstract String saveEmployee(Employee employee);// persist()

	public abstract Employee getEmployee(int empId) throws EmployeeNotFound;// find

	public abstract String updateEmployee(Employee employee);// merge()

	public abstract String deleteEmployee(int empId);// remove

	public abstract List<Employee> getAllEmployee();// creatQuery("query")

	public abstract List<Employee> getEmployeeDesg(String empDesgString);// createQuery("query")

	public abstract List<Employee> getEmployeeBetweenSal(int initialSal, int finalSal);


}
