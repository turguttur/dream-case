package com.dreamgames.backendengineeringcasestudy.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.hibernate.boot.beanvalidation.IntegrationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.dreamgames.backendengineeringcasestudy.dto.EnterTournamentReqDto;
import com.dreamgames.backendengineeringcasestudy.dto.GroupLeaderboardEntryDto;
import com.dreamgames.backendengineeringcasestudy.models.Group;
import com.dreamgames.backendengineeringcasestudy.models.Tournament;
import com.dreamgames.backendengineeringcasestudy.models.User;
import com.dreamgames.backendengineeringcasestudy.models.UserGroup;
import com.dreamgames.backendengineeringcasestudy.repository.GroupRepository;
import com.dreamgames.backendengineeringcasestudy.repository.TournamentRepository;
import com.dreamgames.backendengineeringcasestudy.repository.UserGroupRepository;
import com.dreamgames.backendengineeringcasestudy.repository.UserRepository;

@Component
@Scope("singleton")
public class ConcurrentRequestHandler {
    private final Map<String, ConcurrentLinkedQueue<EnterTournamentReqDto>> countryRequestQueueMap = new ConcurrentHashMap<>();
    private final Set<String> distinctCountries = new HashSet<>();
    private final Map<EnterTournamentReqDto, CountDownLatch> latchMap = new ConcurrentHashMap<>();
    private final long TIMEOUT_SECONDS = 60;
    private final Map<EnterTournamentReqDto, Long> requestTimestamps = new ConcurrentHashMap<>();
    private final List<Long> responses = new ArrayList<>();
    private final ScheduledExecutorService scheuler = Executors.newScheduledThreadPool(1);

    @Autowired
    private TournamentRepository tournamentRepository;

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserGroupRepository userGroupRepository;

    public synchronized List<?> getResponses() {
        return responses;
    }

    public List<GroupLeaderboardEntryDto> handleRequest(EnterTournamentReqDto enterTournamentReqDto) {
        CountDownLatch latch = new CountDownLatch(1);
        ConcurrentLinkedQueue<EnterTournamentReqDto> requestQueue = countryRequestQueueMap.computeIfAbsent(enterTournamentReqDto.getCountry(), k -> new ConcurrentLinkedQueue<>());
        requestQueue.add(enterTournamentReqDto);
        latchMap.put(enterTournamentReqDto, latch);
        if (!distinctCountries.contains(enterTournamentReqDto.getCountry())) {
            distinctCountries.add(enterTournamentReqDto.getCountry());
        }

        List<GroupLeaderboardEntryDto> result = new ArrayList<>();
        if (distinctCountries.size() == 5) {
            result = processRequests();
            prepareNextBatch();
        }

        try {
            if (!latch.await(TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                System.out.println("Countdown latch timed out.");
                throw new IntegrationException(null);
            } 
            return result;
        } catch (InterruptedException e) {
            e.printStackTrace();
            Thread.currentThread().interrupt();
            return null;
        }
    }

    public List<GroupLeaderboardEntryDto> processRequests() {
        // System.out.println(countryRequestQueueMap.size());
        responses.clear();
        for(ConcurrentLinkedQueue<EnterTournamentReqDto> queue: countryRequestQueueMap.values()) {
            EnterTournamentReqDto request = queue.poll();
            if (request != null) {
                // System.out.println(request.getUserId());
                responses.add(request.getUserId());
                requestTimestamps.remove(request);
                CountDownLatch latch = latchMap.remove(request);
                latch.countDown();
            }
        }

        Tournament tournament = tournamentRepository.findFirstByOrderByStartDateDesc().orElse(null);
        List<User> users = userRepository.findAllById(responses);

        Group group = new Group();
        group.setName("Group");
        group.setTournament(tournament);
        groupRepository.save(group);
        
        Integer counter = 0;
        for (User user: users) {
            UserGroup userGroup = new UserGroup();
            userGroup.setGroup(group);
            userGroup.setUser(user);
            userGroup.setScore(counter);
            userGroupRepository.save(userGroup);
            counter++;
        }

        List<UserGroup> sortedUserGroups = userGroupRepository.findByGroupIdOrderByScoreDesc(group.getId());
        List<GroupLeaderboardEntryDto> groupLeaderboard = new ArrayList<>();
        for (UserGroup userGroup: sortedUserGroups) {
            GroupLeaderboardEntryDto entry = new GroupLeaderboardEntryDto();
            entry.setUserId(userGroup.getUser().getId());
            entry.setUsername(userGroup.getUser().getUsername());
            entry.setCountry(userGroup.getUser().getCountry());
            entry.setScore(userGroup.getScore());
            groupLeaderboard.add(entry);
        }
        return groupLeaderboard;

    }

    private void prepareNextBatch() {
        distinctCountries.clear();
        for (ConcurrentLinkedQueue<EnterTournamentReqDto> queue: countryRequestQueueMap.values()) {
            EnterTournamentReqDto reqDto = queue.peek();
            if (reqDto != null) {
                distinctCountries.add(reqDto.getCountry());
            }
        }
    }

    @Scheduled(fixedRate = 10000)
    private void checkRequestTimeouts() {
        long currentTime = System.currentTimeMillis();
        for (Map.Entry<EnterTournamentReqDto, Long> entry: requestTimestamps.entrySet()) {
            if (currentTime - entry.getValue() > TIMEOUT_SECONDS) {
                ConcurrentLinkedQueue<EnterTournamentReqDto> queue = countryRequestQueueMap.get(entry.getKey().getCountry());
                if (queue != null) {
                    queue.remove(entry.getKey());
                }
                requestTimestamps.remove(entry.getKey());
            }
        }
    }



}
