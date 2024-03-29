package com.dreamgames.backendengineeringcasestudy.mapper;

import org.springframework.stereotype.Component;

import com.dreamgames.backendengineeringcasestudy.dto.UserDto;
import com.dreamgames.backendengineeringcasestudy.models.User;

@Component
public class UserMapperImp implements UserMapper {

    @Override
    public User userDtoToUser(UserDto userDto) {
        if (userDto == null) {
            return null;
        }

        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setLevel(userDto.getLevel());
        user.setCoins(userDto.getCoins());
        user.setCounty(userDto.getCountry());
        return user;
    }
    
}
