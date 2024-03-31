package com.dreamgames.backendengineeringcasestudy.service;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dreamgames.backendengineeringcasestudy.dto.EnterTournamentReqDto;
import com.dreamgames.backendengineeringcasestudy.models.TournamentGroup;
import com.dreamgames.backendengineeringcasestudy.models.Tournament;
import com.dreamgames.backendengineeringcasestudy.models.User;
import com.dreamgames.backendengineeringcasestudy.repository.GroupRepository;
import com.dreamgames.backendengineeringcasestudy.repository.TournamentRepository;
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
    private ConcurrentRequestHandler concurrentRequestHandler;

    public String enterTournament(EnterTournamentReqDto enterTournamentReqDto) {

        List<Long> userIds = concurrentRequestHandler.handleRequest(enterTournamentReqDto);
       

        return "ok";
        /* CountDownLatch latch = new CountDownLatch(1);
        enterTournamentReqDto.setLatch(latch);
        concurrentRequestHandler.handleRequest(enterTournamentReqDto);
        try {
            latch.await(100, TimeUnit.SECONDS);
            System.out.println(latch.getCount());
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return "x"; */
    }


}
