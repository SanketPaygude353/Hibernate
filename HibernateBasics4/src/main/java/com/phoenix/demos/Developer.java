package com.phoenix.demos;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="developer3")
public class Developer extends Employee{
	String skillSet;

	public Developer() {
		super();
	}

	public Developer(int v1, String v2, float v3, String skillSet) {
		super(v1, v2, v3);
		this.skillSet = skillSet;
	}

	public String getSkillSet() {
		return skillSet;
	}

	public void setSkillSet(String skillSet) {
		this.skillSet = skillSet;
	}
	
	
	
}
