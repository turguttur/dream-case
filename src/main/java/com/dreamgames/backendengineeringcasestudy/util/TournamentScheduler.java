package com.dreamgames.backendengineeringcasestudy.util;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.dreamgames.backendengineeringcasestudy.models.Group;
import com.dreamgames.backendengineeringcasestudy.models.Reward;
import com.dreamgames.backendengineeringcasestudy.models.Tournament;
import com.dreamgames.backendengineeringcasestudy.models.UserGroup;
import com.dreamgames.backendengineeringcasestudy.repository.RewardRepository;
import com.dreamgames.backendengineeringcasestudy.repository.TournamentRepository;
import com.dreamgames.backendengineeringcasestudy.repository.UserGroupRepository;

@Component
public class TournamentScheduler {
    @Autowired
    private TournamentRepository tournamentRepository;

    @Autowired
    private UserGroupRepository userGroupRepository;

    @Autowired
    private RewardRepository rewardRepository;

    @Scheduled(cron = "0 0 0 * * ?")
    public void createTournamentAtMidnight() {
        Tournament tournament = new Tournament();
        tournamentRepository.save(tournament);
    }

    @Scheduled(cron = "0 20 * * * *", zone = "UTC")
    public void createDailyRewards() {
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

    /* @Scheduled(cron = "0 * * * * ?")
    public void createTournamentEveryMinute() {
        Tournament tournament = new Tournament();
        System.out.println("createTournamentEveryMin");
        tournamentRepository.save(tournament);
    }

    @Scheduled(fixedRate = 10000)
    public void executeEveryTenSeconds() {
        System.out.println("executed");
    } */
}
