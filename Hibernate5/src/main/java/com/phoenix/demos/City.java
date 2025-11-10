package com.phoenix.demos;

import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="city")
//@Access(AccessType.FIELD)
public class City {
	
	@Id
	@Column(name="ID")
	int cityId;
	@Column(name="Name")
	String cityName;
	@Column(name="CountryCode")
	String code;
	@Column(name="District")
	String district;
	@Column(name="Population")
	int population;
	
	public City() {
		super();
	}

	public City(int cityId, String cityName, String code, String district, int population) {
		super();
		this.cityId = cityId;
		this.cityName = cityName;
		this.code = code;
		this.district = district;
		this.population = population;
	}

	public int getCityId() {
		return cityId;
	}

	public void setCityId(int cityId) {
		this.cityId = cityId;
	}

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public int getPopulation() {
		return population;
	}

	public void setPopulation(int population) {
		this.population = population;
	}

	@Override
	public String toString() {
		return "City [cityId=" + cityId + ", cityName=" + cityName + ", code=" + code + ", district=" + district
				+ ", population=" + population + "]";
	}
	
	
	
}
