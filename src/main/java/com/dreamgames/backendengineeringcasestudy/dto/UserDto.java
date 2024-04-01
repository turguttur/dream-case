package com.dreamgames.backendengineeringcasestudy.dto;

import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String username;
    private Integer level;
    private Integer coins;

    @Pattern(regexp = "^(TR|US|UK|FR|DE)$", message = "Country must be one of: TR, US, UK, FR, DE")
    private String country;

    public UserDto() {
        this.level = 1;
        this.coins = 5000;
    }
}
