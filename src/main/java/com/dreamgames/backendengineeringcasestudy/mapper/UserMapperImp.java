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
        user.setCountry(userDto.getCountry());
        return user;
    }

    @Override
    public UserDto userToUserDto(User user) {
        if(user == null) {
            return null;
        }

        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setUsername(user.getUsername());
        userDto.setLevel(user.getLevel());
        userDto.setCoins(user.getCoins());
        userDto.setCountry(user.getCountry());
        return userDto;
    }
    
}
