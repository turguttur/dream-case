package com.dreamgames.backendengineeringcasestudy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dreamgames.backendengineeringcasestudy.models.Tournament;

public interface TournamentRepository extends JpaRepository<Tournament, Long> {}
