package com.levelup.level_up_backend.service;

import com.levelup.level_up_backend.dto.DashboardResponse;
import com.levelup.level_up_backend.dto.GoalStatistics;
import com.levelup.level_up_backend.dto.PlayerDashboardInfo;
import com.levelup.level_up_backend.dto.QuestStatistics;
import com.levelup.level_up_backend.entity.Player;
import com.levelup.level_up_backend.enums.GoalStatus;
import com.levelup.level_up_backend.enums.QuestStatus;
import com.levelup.level_up_backend.exception.ResourceNotFoundException;
import com.levelup.level_up_backend.repository.GoalRepository;
import com.levelup.level_up_backend.repository.PlayerRepository;
import com.levelup.level_up_backend.repository.QuestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardService {
    private final CurrentPlayerService currentPlayerService;
    private final PlayerRepository playerRepository;
    private final GoalRepository goalRepository;
    private final QuestRepository questRepository;

    public DashboardResponse getDashboard(){
       Long playerId = currentPlayerService.getCurrentPlayerId();
        Player player = playerRepository.findById(playerId).orElseThrow(()->new ResourceNotFoundException("Player not found"));
        PlayerDashboardInfo playerInfo = new PlayerDashboardInfo();
        playerInfo.setUsername(player.getUsername());
        playerInfo.setTotalXp(player.getTotalXp());
        playerInfo.setCurrentLevel(player.getCurrentLevel());
        playerInfo.setHunterRank(player.getHunterRank());
        playerInfo.setCreatedAt(player.getCreatedAt());

        GoalStatistics goalStats = new GoalStatistics();
        goalStats.setTotalGoals(goalRepository.countByPlayer_PlayerId(playerId));

        goalStats.setActiveGoals(
                goalRepository.countByPlayer_PlayerIdAndStatus(playerId, GoalStatus.ACTIVE)
        );

        goalStats.setCompletedGoals(
                goalRepository.countByPlayer_PlayerIdAndStatus(playerId, GoalStatus.COMPLETED)
        );

        goalStats.setPausedGoals(
                goalRepository.countByPlayer_PlayerIdAndStatus(playerId, GoalStatus.PAUSED)
        );
        QuestStatistics questStats = new QuestStatistics();
        questStats.setTotalQuests(
                questRepository.countByGoal_Player_PlayerId(playerId)
        );
        questStats.setSuggestedQuests(
                questRepository.countByGoal_Player_PlayerIdAndStatus(
                        playerId, QuestStatus.SUGGESTED
                )
        );

        questStats.setAcceptedQuests(
                questRepository.countByGoal_Player_PlayerIdAndStatus(
                        playerId, QuestStatus.ACCEPTED
                )
        );

        questStats.setCompletedQuests(
                questRepository.countByGoal_Player_PlayerIdAndStatus(
                        playerId, QuestStatus.COMPLETED
                )
        );

        questStats.setRejectedQuests(
                questRepository.countByGoal_Player_PlayerIdAndStatus(
                        playerId, QuestStatus.REJECTED
                )
        );

        questStats.setMissedQuests(
                questRepository.countByGoal_Player_PlayerIdAndStatus(
                        playerId, QuestStatus.MISSED
                )
        );

        questStats.setCancelledQuests(
                questRepository.countByGoal_Player_PlayerIdAndStatus(
                        playerId, QuestStatus.CANCELLED
                )
        );
        DashboardResponse response = new DashboardResponse();
        response.setPlayer(playerInfo);
        response.setGoals(goalStats);
        response.setQuests(questStats);

        return response;
    }

}
