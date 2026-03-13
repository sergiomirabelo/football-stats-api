package com.sergio.footballstats.controller;

import com.sergio.footballstats.model.Player;
import com.sergio.footballstats.repository.PlayerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {

    private final PlayerRepository repository;

    public PlayerController(PlayerRepository repository) {
        this.repository = repository;
    }

    // GET - listar todos os jogadores
    @GetMapping
    public List<Player> getPlayers() {
        return repository.findAll();
    }

    // GET - buscar jogador por ID
    @GetMapping("/{id}")
    public Player getPlayerById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // POST - criar jogador
    @PostMapping
    public Player createPlayer(@RequestBody Player player) {
        return repository.save(player);
    }

    // PUT - atualizar jogador
    @PutMapping("/{id}")
    public Player updatePlayer(@PathVariable Long id, @RequestBody Player playerDetails) {

        Player player = repository.findById(id).orElse(null);

        if (player == null) {
            return null;
        }

        player.setName(playerDetails.getName());
        player.setPosition(playerDetails.getPosition());
        player.setGoals(playerDetails.getGoals());
        player.setAssists(playerDetails.getAssists());
        player.setMatches(playerDetails.getMatches());

        return repository.save(player);
    }

    // DELETE - deletar jogador
    @DeleteMapping("/{id}")
    public void deletePlayer(@PathVariable Long id) {
        repository.deleteById(id);
    }
}