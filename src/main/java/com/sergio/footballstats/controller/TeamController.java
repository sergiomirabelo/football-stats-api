package com.sergio.footballstats.controller;

import com.sergio.footballstats.model.Team;
import com.sergio.footballstats.repository.TeamRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teams")
public class TeamController {

    private final TeamRepository repository;

    public TeamController(TeamRepository repository) {
        this.repository = repository;
    }

    // listar todos os times
    @GetMapping
    public List<Team> getTeams() {
        return repository.findAll();
    }

    // buscar time por id
    @GetMapping("/{id}")
    public Team getTeamById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // criar time
    @PostMapping
    public Team createTeam(@RequestBody Team team) {
        return repository.save(team);
    }

    // deletar time
    @DeleteMapping("/{id}")
    public void deleteTeam(@PathVariable Long id) {
        repository.deleteById(id);
    }
}