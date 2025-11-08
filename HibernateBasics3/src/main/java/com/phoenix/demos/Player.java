package com.phoenix.demos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="player")
public class Player {
    @Id
    @Column(name="playerid")
	int id;
    @Column(name="playername")
	String name;
    @Column(name="jersy")
	int jersy;
    @ManyToOne(targetEntity = Team.class)
	Team team;
	
	public Player() {
		super();
	} 
	public Player(int id, String name, int jersy, Team team) {
		super();
		this.id = id;
		this.name = name;
		this.jersy = jersy;
		this.team = team;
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
	public int getJersy() {
		return jersy;
	}
	public void setJersy(int jersy) {
		this.jersy = jersy;
	}
	public Team getTeam() {
		return team;
	}
	public void setTeam(Team team) {
		this.team = team;
	}
	
}
