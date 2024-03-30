package com.dreamgames.backendengineeringcasestudy.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.dreamgames.backendengineeringcasestudy.models.Tournament;
import com.dreamgames.backendengineeringcasestudy.repository.TournamentRepository;

@Component
public class TournamentScheduler {
    @Autowired
    private TournamentRepository tournamentRepository;

    @Scheduled(cron = "0 0 0 * * ?")
    public void createTournamentAtMidnight() {
        Tournament tournament = new Tournament();
        tournamentRepository.save(tournament);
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
