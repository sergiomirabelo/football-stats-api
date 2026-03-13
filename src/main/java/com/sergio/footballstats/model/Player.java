package com.sergio.footballstats.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String position;
    private int goals;
    private int assists;
    private int matches;

    @ManyToOne
    private Team team;

    public Player() {
    }

    public Player(Long id, String name, String position, int goals, int assists, int matches, Team team) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.goals = goals;
        this.assists = assists;
        this.matches = matches;
        this.team = team;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public int getGoals() {
        return goals;
    }

    public int getAssists() {
        return assists;
    }

    public int getMatches() {
        return matches;
    }

    public Team getTeam() {
        return team;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setGoals(int goals) {
        this.goals = goals;
    }

    public void setAssists(int assists) {
        this.assists = assists;
    }

    public void setMatches(int matches) {
        this.matches = matches;
    }

    public void setTeam(Team team) {
        this.team = team;
    }
}