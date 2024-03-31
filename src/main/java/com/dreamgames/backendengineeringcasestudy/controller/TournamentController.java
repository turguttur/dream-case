package com.dreamgames.backendengineeringcasestudy.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dreamgames.backendengineeringcasestudy.dto.EnterTournamentReqDto;
import com.dreamgames.backendengineeringcasestudy.service.TournamentService;

import java.util.List;
import java.util.concurrent.CountDownLatch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("api/tournament")
public class TournamentController {    
    @Autowired
    private TournamentService tournamentService;

    @PostMapping
    public String postMethodName(@RequestBody EnterTournamentReqDto body) {
        return tournamentService.enterTournament(body);
    }
    

}
