package com.dreamgames.backendengineeringcasestudy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dreamgames.backendengineeringcasestudy.models.Reward;

public interface RewardRepository extends JpaRepository<Reward, Long> {
    Reward findByUserId(Long userId);
}
