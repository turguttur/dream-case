package com.dreamgames.backendengineeringcasestudy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dreamgames.backendengineeringcasestudy.models.TournamentGroup;

public interface GroupRepository extends JpaRepository<TournamentGroup, Long> {}
