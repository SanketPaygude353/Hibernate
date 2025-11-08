package com.phoenix.demos;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
//@Table(name="employee")
public class Employee {
	
	@Id
	int empId;
	String empName;
	@Embedded
	CustomDate birthDate;
	
	
	public Employee() {
		super();
	}


	public Employee(int empId, String empName, CustomDate birthDate) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.birthDate = birthDate;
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


	public CustomDate getBirthDate() {
		return birthDate;
	}


	public void setBirthDate(CustomDate birthDate) {
		this.birthDate = birthDate;
	}
	
	
	
}
