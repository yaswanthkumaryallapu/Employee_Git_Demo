package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.employee.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	/*
	 * persist() merge() remove() find() -> row Operation
	 */
	@Query("select e from Employee e where e.empDesg=?1")
	public abstract List<Employee> getEmployeeDesg(String empDesg);// createQuery("query")
	@Query("select e from Employee e where e.empSal between ?1 and ?2")
	public abstract List<Employee> getEmployeeBetweenSal(int initialSal, int finalSal);

}

//Repository
//CrudRepository
//JpaRespository