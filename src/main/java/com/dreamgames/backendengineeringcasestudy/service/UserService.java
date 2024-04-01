package com.dreamgames.backendengineeringcasestudy.service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dreamgames.backendengineeringcasestudy.dto.UserDto;
import com.dreamgames.backendengineeringcasestudy.mapper.UserMapper;
import com.dreamgames.backendengineeringcasestudy.models.Group;
import com.dreamgames.backendengineeringcasestudy.models.Reward;
import com.dreamgames.backendengineeringcasestudy.models.Tournament;
import com.dreamgames.backendengineeringcasestudy.models.User;
import com.dreamgames.backendengineeringcasestudy.models.UserGroup;
import com.dreamgames.backendengineeringcasestudy.repository.GroupRepository;
import com.dreamgames.backendengineeringcasestudy.repository.RewardRepository;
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
    private RewardRepository rewardRepository;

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
            Integer currentLevel = user.get().getLevel();
            Integer currentCoins = user.get().getCoins();
            currentLevel += 1;
            currentCoins += userDto.getCoins();
            
            user.get().setLevel(currentLevel);
            user.get().setCoins(currentCoins);

            User updatedUser = userRepository.save(user.get());
            UserDto updatedUserDto = userMapper.userToUserDto(updatedUser);

            LocalDateTime time = LocalDateTime.now();
            Tournament activeTournament = tournamentRepository.findFirstByOrderByStartDateDesc().orElse(null);
            if (activeTournament != null 
                && activeTournament.getStartDate().isBefore(time) 
                && activeTournament.getEndDate().isAfter(time)) {
                Long tournamentId = activeTournament.getId();
                Long userId = user.get().getId();
                UserGroup userGroup = userGroupRepository.findByUserIdAndTournamentId(userId, tournamentId);
                if (userGroup != null) {
                    Integer score = userGroup.getScore();
                    score++;
                    userGroup.setScore(score);
                    userGroupRepository.save(userGroup);
                }
            }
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

    public UserDto claimReward(Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        Reward reward = rewardRepository.findByUserId(userId);

        Integer currentCoins = user.getCoins();
        currentCoins += reward.getReward();
        user.setCoins(currentCoins);
        reward.setIsRewardTaken(true);
        
        User updatedUser = userRepository.save(user);
        Reward updatedReward = rewardRepository.save(reward);
        UserDto updatedUserDto = userMapper.userToUserDto(updatedUser);
        return updatedUserDto;
    }

    public void createUserRewards(Long userId) {
        Tournament tournament = tournamentRepository.findFirstByOrderByStartDateDesc().orElse(null);
        List<Group> groups = tournament.getGroups();
        for (Group group: groups) {
            Long groupId = group.getId();
            List<UserGroup> userGroups = userGroupRepository.findByGroupIdOrderByScoreDesc(groupId);
            
            UserGroup firstUserGroup = userGroups.get(0);
            UserGroup secondUserGroup = userGroups.get(1);

            Reward firstReward = new Reward();
            firstReward.setReward(10000);
            firstReward.setUser(firstUserGroup.getUser());
            firstReward.setTournament(tournament);
            Reward secondReward = new Reward();
            secondReward.setReward(5000);
            secondReward.setUser(secondUserGroup.getUser());
            secondReward.setTournament(tournament);

            rewardRepository.save(firstReward);
            rewardRepository.save(secondReward);
        }
    }

}
