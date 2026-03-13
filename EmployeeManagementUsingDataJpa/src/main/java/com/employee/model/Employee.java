package com.employee.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cts_emp_info")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
	@Id
	@Column(name = "empno", length = 10)
	@Min(value = 1, message = "EmpId cannot be negitive")
	private int empId;
	@Size(min = 6,max = 15,message = "Emp Name must be 6 to 15")
	@NotBlank(message = "Emp Name cannot be Empty/Blank/Null")
	@Column(name = "ename", nullable = false, length = 15)
	private String empName;
	@Min(value = 1000,message="Salary canot be below 1000")
	@Max(value = 100000,message = "Salary cannot above 100000")
	private int empSal;
	@NotEmpty(message="Designation cannot null/empty")
	private String empDesg;
}

