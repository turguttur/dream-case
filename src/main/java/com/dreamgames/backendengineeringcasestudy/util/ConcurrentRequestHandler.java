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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.dreamgames.backendengineeringcasestudy.dto.EnterTournamentReqDto;
import com.dreamgames.backendengineeringcasestudy.models.TournamentGroup;
import com.dreamgames.backendengineeringcasestudy.models.Tournament;
import com.dreamgames.backendengineeringcasestudy.models.User;
import com.dreamgames.backendengineeringcasestudy.repository.GroupRepository;
import com.dreamgames.backendengineeringcasestudy.repository.TournamentRepository;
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
    TournamentRepository tournamentRepository;

    @Autowired
    GroupRepository groupRepository;

    @Autowired
    UserRepository userRepository;

    public synchronized List<?> getResponses() {
        return responses;
    }

    public List<Long> handleRequest(EnterTournamentReqDto enterTournamentReqDto) {
        CountDownLatch latch = new CountDownLatch(1);
        ConcurrentLinkedQueue<EnterTournamentReqDto> requestQueue = countryRequestQueueMap.computeIfAbsent(enterTournamentReqDto.getCountry(), k -> new ConcurrentLinkedQueue<>());
        requestQueue.add(enterTournamentReqDto);
        latchMap.put(enterTournamentReqDto, latch);
        if (!distinctCountries.contains(enterTournamentReqDto.getCountry())) {
            distinctCountries.add(enterTournamentReqDto.getCountry());
        }

        if (distinctCountries.size() == 5) {
            processRequests();
            prepareNextBatch();
        }

        try {
            if (!latch.await(TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                System.out.println("Countdown latch timed out.");
            } 
            return responses;
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return new ArrayList<Long>();
        }
    }

    public void processRequests() {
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

        // List<User> users = userRepository.findAllById(responses);
        // System.out.println(users.toString());
        // Optional<Tournament> tournament = tournamentRepository.findById(new Long(1));
        TournamentGroup group = new TournamentGroup();
        Tournament tournament = tournamentRepository.findById((long) 1).orElse(null);
        group.setName("ggggruop");
        group.setTournament(tournament);
        // System.out.println(tournament.isPresent());
        // System.out.println(tournament.get().getName());
        //System.out.println(tournament.get().toString());
        groupRepository.save(group);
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
