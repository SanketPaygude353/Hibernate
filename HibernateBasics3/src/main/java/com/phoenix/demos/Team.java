package com.phoenix.demos;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="team")
public class Team {

	@Id
	@Column(name="id")
	int id;
	@Column(name="name")
	String name;
	@OneToMany(targetEntity = Player.class, cascade = CascadeType.ALL)
	Set <Player> batters;
	
	public Team() {
		super();
	}

	public Team(int id, String name, Set<Player> batters) {
		super();
		this.id = id;
		this.name = name;
		this.batters = batters;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Set<Player> getBatters() {
		return batters;
	}

	public void setBatters(Set<Player> batters) {
		this.batters = batters;
	}
	
	
}
