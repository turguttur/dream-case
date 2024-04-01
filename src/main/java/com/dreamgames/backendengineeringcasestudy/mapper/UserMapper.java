package com.dreamgames.backendengineeringcasestudy.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.dreamgames.backendengineeringcasestudy.dto.UserDto;
import com.dreamgames.backendengineeringcasestudy.models.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
    User userDtoToUser(UserDto userDto);
    UserDto userToUserDto(User user);
}
