package com.sergio.footballstats.repository;

import com.sergio.footballstats.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, Long> {

}