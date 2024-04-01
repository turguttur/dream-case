package com.dreamgames.backendengineeringcasestudy.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.dreamgames.backendengineeringcasestudy.models.UserGroup;

public interface UserGroupRepository extends JpaRepository<UserGroup, Long> {
    List<UserGroup> findByGroupIdOrderByScoreDesc(Long groupId);
    List<UserGroup> findByGroup_Tournament_Id(Long tournamentId);

    @Query("SELECT SUM(ug.score) FROM UserGroup ug " +
            "JOIN ug.group g " +
            "JOIN g.tournament t " +
            "WHERE ug.user.country = :country AND t.id = :tournamentId")
    Integer sumScoresByCountryAndTournamentId(@Param("country") String country, @Param("tournamentId") Long tournamentId);

    @Query("SELECT ug FROM UserGroup ug " +
            "JOIN ug.group g " +
            "JOIN g.tournament t " +
            "WHERE ug.user.id = :userId AND t.id = :tournamentId")
    UserGroup findByUserIdAndTournamentId(@Param(value = "userId") Long userId, @Param("tournamentId") Long tournamentId);
}
