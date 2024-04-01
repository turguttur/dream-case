package com.dreamgames.backendengineeringcasestudy.repository;

import java.util.Optional;

import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.dreamgames.backendengineeringcasestudy.models.Tournament;

public interface TournamentRepository extends JpaRepository<Tournament, Long> {
   Optional<Tournament> findFirstByOrderByStartDateDesc();
}
