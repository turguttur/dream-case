package com.dreamgames.backendengineeringcasestudy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dreamgames.backendengineeringcasestudy.models.Group;

public interface GroupRepository extends JpaRepository<Group, Long> {
    Group findByIdAndTournamentId(Long id, Long tournamentId);
}
