package com.dreamgames.backendengineeringcasestudy.service;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dreamgames.backendengineeringcasestudy.dto.CountryLeaderboardEntryDto;
import com.dreamgames.backendengineeringcasestudy.dto.EnterTournamentReqDto;
import com.dreamgames.backendengineeringcasestudy.dto.GroupLeaderboardEntryDto;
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
import com.dreamgames.backendengineeringcasestudy.util.ConcurrentRequestHandler;

@Service
public class TournamentService {
    // private volatile CountDownLatch latch = new CountDownLatch(5);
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
    private ConcurrentRequestHandler concurrentRequestHandler;

    public List<GroupLeaderboardEntryDto> enterTournament(Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        Reward reward = rewardRepository.findByUserId(userId);
        boolean isRewardTaken = true;
        if (reward != null)
            isRewardTaken = reward.getIsRewardTaken();
        boolean optedIn = user != null && user.getLevel() >= 20 && user.getCoins() >= 1000 && isRewardTaken;
        if (optedIn) {
            EnterTournamentReqDto enterTournamentReqDto = new EnterTournamentReqDto();
            enterTournamentReqDto.setUserId(userId);
            enterTournamentReqDto.setCountry(user.getCountry());
            enterTournamentReqDto.setUsername(user.getUsername());
            List<GroupLeaderboardEntryDto> result  = concurrentRequestHandler.handleRequest(enterTournamentReqDto);
            return result;
        }
        return null;
    }


    public List<GroupLeaderboardEntryDto> getGroupLeaderboard(Long groupId) {
        List<GroupLeaderboardEntryDto> groupLeaderboard = new ArrayList<>();
        List<UserGroup> userGroups = userGroupRepository.findByGroupIdOrderByScoreDesc(groupId);
        for (UserGroup userGroup: userGroups) {
            GroupLeaderboardEntryDto groupLeaderboardEntryDto = new GroupLeaderboardEntryDto();
            groupLeaderboardEntryDto.setUserId(userGroup.getUser().getId());
            groupLeaderboardEntryDto.setUsername(userGroup.getUser().getUsername());
            groupLeaderboardEntryDto.setCountry(userGroup.getUser().getCountry());
            groupLeaderboardEntryDto.setScore(userGroup.getScore());
            groupLeaderboard.add(groupLeaderboardEntryDto);
        }
        return groupLeaderboard;
    }

    public List<CountryLeaderboardEntryDto> getCountryLeaderboard(Long tournamentId) {
        List<String> countries = Arrays.asList("TR", "US", "UK", "DE", "FR");
        List<CountryLeaderboardEntryDto> countryLeaderboard = new ArrayList<>();
        for (String country: countries) {
            Integer sum = userGroupRepository.sumScoresByCountryAndTournamentId(country, tournamentId);
            CountryLeaderboardEntryDto countryLeaderboardEntryDto = new CountryLeaderboardEntryDto();
            countryLeaderboardEntryDto.setCountry(country);
            countryLeaderboardEntryDto.setTotalScore(sum);
            countryLeaderboard.add(countryLeaderboardEntryDto);
        }
        countryLeaderboard.sort(Comparator.comparingInt(CountryLeaderboardEntryDto::getTotalScore).reversed());
        return countryLeaderboard;
    }


}
