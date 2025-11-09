package com.phoenix.demos;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

//@Entity   this is for single table
//@Table(name="employee")
//@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
//@DiscriminatorColumn(name="employee")
//@DiscriminatorValue(value = "E")

@Entity   
@Table(name="employee3")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Employee {
	@Id
	@Column(name="empId")
	int empId;
	@Column(name="empName")
	String empName;
	@Column(name="salary")
	float salary;
	
	public Employee() {
		super();
	}
	public Employee(int empId, String empName, float salary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
}
