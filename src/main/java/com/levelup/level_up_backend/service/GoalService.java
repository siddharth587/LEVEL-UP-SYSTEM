package com.levelup.level_up_backend.service;

import com.levelup.level_up_backend.dto.CreateGoalRequest;
import com.levelup.level_up_backend.dto.GoalResponse;
import com.levelup.level_up_backend.dto.UpdateGoalRequest;
import com.levelup.level_up_backend.entity.Goal;
import com.levelup.level_up_backend.entity.Player;
import com.levelup.level_up_backend.entity.Quest;
import com.levelup.level_up_backend.entity.XPTransaction;
import com.levelup.level_up_backend.enums.GoalStatus;
import com.levelup.level_up_backend.exception.ResourceNotFoundException;
import com.levelup.level_up_backend.repository.GoalRepository;
import com.levelup.level_up_backend.repository.PlayerRepository;
import com.levelup.level_up_backend.repository.QuestRepository;
import com.levelup.level_up_backend.repository.XPTransactionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GoalService {
    private final GoalRepository goalRepository;
    private final PlayerRepository playerRepository;
    private final CurrentPlayerService currentPlayerService;
    private final QuestRepository questRepository;
    private final XPTransactionRepository xpTransactionRepository;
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

        return mapToResponse(savedGoal);
    }


    public List<GoalResponse> getAllGoals() {
        Long playerId = currentPlayerService.getCurrentPlayerId();

        List<Goal> goals = goalRepository.findAllByPlayer_PlayerId(playerId);
        return goals.stream()
                .map(this::mapToResponse)
                .toList();
    }


    private GoalResponse mapToResponse(Goal goal){
        GoalResponse response = new GoalResponse();
        response.setGoalId(goal.getGoalId());
        response.setTitle(goal.getTitle());
        response.setDescription(goal.getDescription());
        response.setGoalCategory(goal.getGoalCategory());
        response.setDifficulty(goal.getDifficulty());
        response.setGoalStatus(goal.getStatus());
        response.setTargetDate(goal.getTargetDate());
        response.setCreatedAt(goal.getCreatedAt());
        response.setUpdatedAt(goal.getUpdatedAt());

        return response;
    }
    public GoalResponse getGoalById(Long goalId) {
      Long playerId = currentPlayerService.getCurrentPlayerId();
      Goal goal = goalRepository.findByGoalIdAndPlayer_PlayerId(goalId,playerId).orElseThrow(()-> new ResourceNotFoundException("Goal not found"));
      return mapToResponse(goal);
    }
    public GoalResponse updateGoal(Long goalId, UpdateGoalRequest request){
        Long playerID = currentPlayerService.getCurrentPlayerId();
        Goal goal = goalRepository.findByGoalIdAndPlayer_PlayerId(goalId,playerID).orElseThrow(()->new ResourceNotFoundException("Goal not Found"));
        goal.setTitle(request.getTitle());
        goal.setDescription(request.getDescription());
        goal.setGoalCategory(request.getGoalCategory());
        goal.setDifficulty(request.getDifficulty());
        goal.setTargetDate(request.getTargetDate());
        Goal updatedGoal = goalRepository.save(goal);
        return mapToResponse(updatedGoal);
    }

    @Transactional
    public void deleteGoal(Long goalId) {

        Long playerId = currentPlayerService.getCurrentPlayerId();

        Goal goal = goalRepository.findByGoalIdAndPlayer_PlayerId(goalId,playerId).orElseThrow(()->new ResourceNotFoundException("Goal not found"));

        List<Quest> quests = questRepository.findAllByGoal_GoalId(goalId);

        List<Long> questIds = quests.stream()
                .map(Quest::getQuestId)
                .toList();
        if (!questIds.isEmpty()) {

            List<XPTransaction> transactions =
                    xpTransactionRepository.findAllByQuest_QuestIdIn(questIds);
            for (XPTransaction transaction : transactions) {
                transaction.setQuest(null);
            }

            xpTransactionRepository.saveAll(transactions);
            questRepository.deleteAll(quests);
        }
        goalRepository.delete(goal);
    }
    public Goal getOwnedGoal(Long goalId){
        Long playerId = currentPlayerService.getCurrentPlayerId();

        Goal goal = goalRepository
                .findByGoalIdAndPlayer_PlayerId(goalId, playerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Goal not found"));

        return goal;
    }

}

