package com.dreamgames.backendengineeringcasestudy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dreamgames.backendengineeringcasestudy.models.User;

public interface UserRepository extends JpaRepository<User, Long> {}
