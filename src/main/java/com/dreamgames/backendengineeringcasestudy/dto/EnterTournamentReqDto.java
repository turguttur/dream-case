package com.dreamgames.backendengineeringcasestudy.dto;

import java.util.concurrent.CountDownLatch;

import lombok.Data;

@Data
public class EnterTournamentReqDto {
    private Long userId;
    private String username;
    private String country;
    private CountDownLatch latch;

    @Override
    public int hashCode() {
        return userId.hashCode();
    }
}
