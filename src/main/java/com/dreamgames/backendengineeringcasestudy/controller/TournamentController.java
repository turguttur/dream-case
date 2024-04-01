package com.dreamgames.backendengineeringcasestudy.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dreamgames.backendengineeringcasestudy.dto.CountryLeaderboardEntryDto;
import com.dreamgames.backendengineeringcasestudy.dto.GroupLeaderboardEntryDto;
import com.dreamgames.backendengineeringcasestudy.service.TournamentService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("api/tournament")
public class TournamentController {    
    @Autowired
    private TournamentService tournamentService;

    @PostMapping("/enter")
    public ResponseEntity<List<GroupLeaderboardEntryDto>> postMethodName(@RequestParam(value = "userId") Long userId) {
        List<GroupLeaderboardEntryDto> groupLeaderboard = tournamentService.enterTournament(userId);
        if (groupLeaderboard != null)
            return ResponseEntity.ok(groupLeaderboard);
        return ResponseEntity.badRequest().build();
    }  

    @GetMapping("/leaderboard/country")
    public ResponseEntity<List<CountryLeaderboardEntryDto>> getCountryLeaderboard(@RequestParam(value = "tournamentId") Long tournamentId) {
        List<CountryLeaderboardEntryDto> result =  tournamentService.getCountryLeaderboard(tournamentId);
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/leaderboard/group")
    public ResponseEntity<List<GroupLeaderboardEntryDto>> getMethodName(@RequestParam(value = "groupId") Long groupId) {
        List<GroupLeaderboardEntryDto> result = tournamentService.getGroupLeaderboard(groupId);
        return ResponseEntity.ok(result);
    }
    
}
