package com.phoenix.demos;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="declarativedeveloper3")
public class DeclarativeDeveloper extends Developer{
	String language;

	public DeclarativeDeveloper() {
		super();
	}

	public DeclarativeDeveloper(int v1, String v2, float v3,String v4, String language) {
		super(v1,v2,v3,v4);
		this.language = language;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}
	
	
	
	
}
