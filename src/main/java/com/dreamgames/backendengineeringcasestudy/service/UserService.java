package com.dreamgames.backendengineeringcasestudy.service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dreamgames.backendengineeringcasestudy.dto.UserDto;
import com.dreamgames.backendengineeringcasestudy.mapper.UserMapper;
import com.dreamgames.backendengineeringcasestudy.models.User;
import com.dreamgames.backendengineeringcasestudy.models.UserGroup;
import com.dreamgames.backendengineeringcasestudy.repository.GroupRepository;
import com.dreamgames.backendengineeringcasestudy.repository.TournamentRepository;
import com.dreamgames.backendengineeringcasestudy.repository.UserGroupRepository;
import com.dreamgames.backendengineeringcasestudy.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TournamentRepository tournamentRepository;

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private UserGroupRepository userGroupRepository;

    @Autowired
    private UserMapper userMapper;

    public UserDto getUserById(Long id) {
        Optional<User> user = userRepository.findById(id);
        UserDto userDto = userMapper.userToUserDto(user.get());
        return userDto;
    }

    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
        .map(userMapper::userToUserDto)
        .collect(Collectors.toList());
    }

    public UserDto createUser(UserDto userDto) {
        User user = userRepository.save(userMapper.userDtoToUser(userDto));
        UserDto createdUserDto = userMapper.userToUserDto(user);
        createdUserDto.setId(user.getId()); 
        return createdUserDto;
    }

    public UserDto updateUser(Long id, UserDto userDto) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            user.get().setCoins(userDto.getCoins());
            user.get().setLevel(userDto.getLevel());

            User updatedUser = userRepository.save(user.get());
            UserDto updatedUserDto = userMapper.userToUserDto(updatedUser);
            updatedUserDto.setId(updatedUser.getId());
            return updatedUserDto;
        }
        return null;
    }

    public boolean deleteUser(Long id) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Integer getUserRank(Long tournamentId, Long userId) {
        List<UserGroup> userGroups = userGroupRepository.findByGroup_Tournament_Id(tournamentId);
        userGroups.sort(Comparator.comparingInt(UserGroup::getScore).reversed());
        Integer rank = 1;
        for (UserGroup userGroup: userGroups) {
            if (userGroup.getUser().getId() == userId) {
                return rank;
            }
           rank++;
        }
        return -1;
    }

}
