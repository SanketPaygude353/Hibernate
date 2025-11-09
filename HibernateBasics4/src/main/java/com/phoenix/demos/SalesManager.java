package com.phoenix.demos;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="salesmanager3")
public class SalesManager extends Employee{
	float target;

	public SalesManager() {
		super();
	}

	public SalesManager(int v1, String v2, float v3, float target) {
		super(v1,v2,v3);
		this.target = target;
	}

	public float getTarget() {
		return target;
	}

	public void setTarget(float target) {
		this.target = target;
	}
	
	
}
