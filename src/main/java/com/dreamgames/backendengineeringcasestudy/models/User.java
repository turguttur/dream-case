package com.dreamgames.backendengineeringcasestudy.models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private Integer level;
    private Integer coins;
    private String country;

    @OneToMany(mappedBy = "user")
    private List<UserGroup> userGroups;

    @OneToMany(mappedBy = "user")
    private List<Reward> rewards;
}
