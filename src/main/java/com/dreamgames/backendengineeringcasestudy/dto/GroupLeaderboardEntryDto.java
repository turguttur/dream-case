package com.dreamgames.backendengineeringcasestudy.dto;

import lombok.Data;

@Data
public class GroupLeaderboardEntryDto {
    private Long userId;
    private String username;
    private String country;
    private Integer score;
}
