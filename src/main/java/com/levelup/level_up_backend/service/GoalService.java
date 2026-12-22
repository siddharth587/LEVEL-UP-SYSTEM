package com.levelup.level_up_backend.service;

import com.levelup.level_up_backend.dto.CreateGoalRequest;
import com.levelup.level_up_backend.dto.GoalResponse;
import com.levelup.level_up_backend.entity.Goal;
import com.levelup.level_up_backend.entity.Player;
import com.levelup.level_up_backend.enums.GoalStatus;
import com.levelup.level_up_backend.exception.ResourceNotFoundException;
import com.levelup.level_up_backend.repository.GoalRepository;
import com.levelup.level_up_backend.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GoalService {
    private final GoalRepository goalRepository;
    private final PlayerRepository playerRepository;
    private final CurrentPlayerService currentPlayerService;
    public GoalResponse createGoal(CreateGoalRequest request) {
        Long playerId = currentPlayerService.getCurrentPlayerId();
        Player player = playerRepository.findById(playerId).orElseThrow(()-> new ResourceNotFoundException("Player not found"));
        Goal goal = new Goal();
        goal.setTitle(request.getTitle());
        goal.setDescription(request.getDescription());
        goal.setGoalCategory(request.getGoalCategory());
        goal.setDifficulty(request.getDifficulty());
        goal.setTargetDate(request.getTargetDate());
        goal.setStatus(GoalStatus.ACTIVE);
        goal.setPlayer(player);
        Goal savedGoal = goalRepository.save(goal);
        GoalResponse response = new GoalResponse();
        response.setGoalId(savedGoal.getGoalId());
        response.setTitle(savedGoal.getTitle());
        response.setDescription(savedGoal.getDescription());
        response.setGoalCategory(savedGoal.getGoalCategory());
        response.setDifficulty(savedGoal.getDifficulty());
        response.setGoalStatus(savedGoal.getStatus());
        response.setTargetDate(savedGoal.getTargetDate());
        response.setCreatedAt(savedGoal.getCreatedAt());
        response.setUpdatedAt(savedGoal.getUpdatedAt());
        return response;
    }
}

