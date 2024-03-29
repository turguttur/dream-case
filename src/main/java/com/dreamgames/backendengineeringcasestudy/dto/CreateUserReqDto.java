package com.dreamgames.backendengineeringcasestudy.dto;

import lombok.Data;

@Data
public class CreateUserReqDto {
    private String username;
    private Integer level;
    private Integer coins;
    private String country;
}
