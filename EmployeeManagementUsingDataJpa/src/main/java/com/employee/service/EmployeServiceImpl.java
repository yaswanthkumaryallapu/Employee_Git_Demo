package com.employee.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

import com.employee.exception.EmployeeNotFound;
import com.employee.model.Employee;
import com.employee.repository.EmployeeRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EmployeServiceImpl implements EmployeeService {

	
	EmployeeRepository repository;
	
	@Override
	public String saveEmployee(Employee employee) {
		repository.save(employee);
		return "Employee Saved Successfully";
	}

	@Override
	public String updateEmployee(Employee employee) {
		repository.save(employee);
		return "Employee Updated Successfully";
	}

	@Override
	public String deleteEmployee(int empId) {
		repository.deleteById(empId);
		return "Employee Deleted";
	}
	
	@Override
	public Employee getEmployee(int empId) throws EmployeeNotFound {
		Optional<Employee> optional = repository.findById(empId);
		if(optional.isEmpty()) {
			throw new EmployeeNotFound("No Employee found With Given Id");
		}
		else {
			return optional.get();
		}
	}


	@Override
	public List<Employee> getAllEmployee() {

		return repository.findAll();
	}

	@Override
	public List<Employee> getEmployeeDesg(String empDesg) {

		return repository.getEmployeeDesg(empDesg);
	}

	@Override
	public List<Employee> getEmployeeBetweenSal(int initialSal, int finalSal) {

		return repository.getEmployeeBetweenSal(initialSal, finalSal);
	}

}
