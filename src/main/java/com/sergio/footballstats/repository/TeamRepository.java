package com.sergio.footballstats.repository;

import com.sergio.footballstats.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepository extends JpaRepository<Team, Long> {
}