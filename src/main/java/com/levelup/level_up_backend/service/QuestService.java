package com.levelup.level_up_backend.service;

import com.levelup.level_up_backend.dto.CreateQuestRequest;
import com.levelup.level_up_backend.dto.QuestHistoryResponse;
import com.levelup.level_up_backend.dto.QuestResponse;
import com.levelup.level_up_backend.dto.UpdateQuestRequest;
import com.levelup.level_up_backend.entity.Goal;
import com.levelup.level_up_backend.entity.Quest;
import com.levelup.level_up_backend.enums.Difficulty;
import com.levelup.level_up_backend.enums.QuestStatus;
import com.levelup.level_up_backend.exception.InvalidQuestStatusException;
import com.levelup.level_up_backend.exception.ResourceNotFoundException;
import com.levelup.level_up_backend.repository.GoalRepository;
import com.levelup.level_up_backend.repository.QuestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor // generate constructor for all final fields
public class QuestService {
    private final QuestRepository questRepository;
    private final CurrentPlayerService currentPlayerService;
    private final XpService xpService;
    private final GoalRepository goalRepository;

    public QuestResponse acceptQuest(Long questId){
        Quest quest = getOwnedQuest(questId);
        if(quest.getStatus() == QuestStatus.SUGGESTED){
            quest.setStatus(QuestStatus.ACCEPTED);
            questRepository.save(quest);
            return mapToResponse(quest);

        }
        else{
            throw new InvalidQuestStatusException("Quest cannot be accepted because its current status is: " + quest.getStatus());
        }
    }
    public QuestResponse rejectQuest(Long questId){
        Quest quest = getOwnedQuest(questId);
        if(quest.getStatus() == QuestStatus.SUGGESTED){
            quest.setStatus(QuestStatus.REJECTED);
            questRepository.save(quest);
            return mapToResponse(quest);
        }
        else{
            throw new InvalidQuestStatusException("Quest cannot be rejected because its current status is: " + quest.getStatus());
        }
    }
    @Transactional
    public QuestResponse completeQuest(Long questId){
        Quest quest = getOwnedQuest(questId);
        if(quest.getStatus() == QuestStatus.ACCEPTED){
            quest.setStatus(QuestStatus.COMPLETED);
            quest.setCompletedAt(LocalDateTime.now());
            questRepository.save(quest);
            xpService.awardXp(questId);
            return mapToResponse(quest);
        }
        else{
            throw new InvalidQuestStatusException("Quest could not be completed as it's current status:"+quest.getStatus());
        }
    }
    @Transactional
    public QuestResponse cancelQuest(Long questId) {
        Quest quest = getOwnedQuest(questId);

        if (quest.getStatus() == QuestStatus.ACCEPTED) {
            quest.setStatus(QuestStatus.CANCELLED);
            questRepository.save(quest);
            xpService.deductXp(questId);
            return mapToResponse(quest);
        } else {
            throw new InvalidQuestStatusException(
                    "Quest could not be cancelled as it's current status: "
                            + quest.getStatus());
        }
    }
    @Transactional
    public void markOverdueQuestsAsMissed() {
        List<Quest> quests = questRepository.findByStatusAndDueDateBefore(
                QuestStatus.ACCEPTED, LocalDate.now());

        for (Quest quest : quests) {
            quest.setStatus(QuestStatus.MISSED);
            questRepository.save(quest);
            xpService.deductXp(quest.getQuestId());
        }
    }
    private Quest getOwnedQuest(Long questId) {
        Long playerId = currentPlayerService.getCurrentPlayerId();

        return questRepository
                .findByQuestIdAndGoal_Player_PlayerId(questId, playerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Quest not found with ID: " + questId));
    }
    private Integer calculateXpReward(Difficulty difficulty) {
        return switch (difficulty) {
            case EASY -> 20;
            case MEDIUM -> 40;
            case HARD -> 70;
        };
    }

    private Integer calculateXpPenalty(Difficulty difficulty) {
        return switch (difficulty) {
            case EASY -> 10;
            case MEDIUM -> 20;
            case HARD -> 35;
        };
    }
    @Transactional
    public QuestResponse createQuest(Long goalId, CreateQuestRequest request) {

        Long playerId = currentPlayerService.getCurrentPlayerId();

        Goal goal = goalRepository
                .findByGoalIdAndPlayer_PlayerId(goalId, playerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Goal not found"));

        Quest quest = new Quest();

        quest.setTitle(request.getTitle());
        quest.setDescription(request.getDescription());
        quest.setDifficulty(request.getDifficulty());
        quest.setDueDate(request.getDueDate());

        quest.setXpReward(calculateXpReward(request.getDifficulty()));
        quest.setXpPenalty(calculateXpPenalty(request.getDifficulty()));

        quest.setStatus(QuestStatus.SUGGESTED);
        quest.setGoal(goal);

        Quest savedQuest = questRepository.save(quest);

        return mapToResponse(savedQuest);
    }
    private QuestResponse mapToResponse(Quest quest) {
        QuestResponse response = new QuestResponse();

        response.setQuestId(quest.getQuestId());
        response.setTitle(quest.getTitle());
        response.setDescription(quest.getDescription());
        response.setDifficulty(quest.getDifficulty());
        response.setXpReward(quest.getXpReward());
        response.setXpPenalty(quest.getXpPenalty());
        response.setStatus(quest.getStatus());
        response.setDueDate(quest.getDueDate());
        response.setCompletedAt(quest.getCompletedAt());

        return response;
    }
    public List<QuestResponse> getQuestsByGoal(Long goalId){
        Long playerId = currentPlayerService.getCurrentPlayerId();
        Goal goal = goalRepository
                .findByGoalIdAndPlayer_PlayerId(goalId, playerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Goal not found"));
        List<Quest> quests = questRepository.findAllByGoal_GoalIdAndGoal_Player_PlayerId(goalId,playerId);
        return quests.stream().map(this::mapToResponse).toList();
    }
    public QuestResponse getQuestById(Long questId){
        Long playerId = currentPlayerService.getCurrentPlayerId();
        Quest quest = questRepository.findByQuestIdAndGoal_Player_PlayerId(questId,playerId).orElseThrow(()->new ResourceNotFoundException("Quest not found"));
        return mapToResponse(quest);
    }
    @Transactional
    public QuestResponse updateQuest(Long questId, UpdateQuestRequest request){
        Long playerId = currentPlayerService.getCurrentPlayerId();
        Quest quest = questRepository.findByQuestIdAndGoal_Player_PlayerId(questId,playerId).orElseThrow(()->new ResourceNotFoundException("Quest not found"));
        if (quest.getStatus() != QuestStatus.SUGGESTED) {
            throw new InvalidQuestStatusException(
                    "Only suggested quests can be updated"
            );
        }
        quest.setTitle(request.getTitle());
        quest.setDescription(request.getDescription());
        quest.setDifficulty(request.getDifficulty());
        quest.setXpReward(calculateXpReward(request.getDifficulty()));
        quest.setXpPenalty(calculateXpPenalty(request.getDifficulty()));
        quest.setDueDate(request.getDueDate());
        questRepository.save(quest);
        return mapToResponse(quest);
    }
    @Transactional
    public void deleteQuest(Long questId){
      Quest quest = getOwnedQuest(questId);
        if (quest.getStatus() != QuestStatus.SUGGESTED &&
                quest.getStatus() != QuestStatus.REJECTED) {
            throw new InvalidQuestStatusException(
                    "Only suggested or rejected quests can be deleted"
            );
        }
      questRepository.delete(quest);
    }
    @Transactional(readOnly = true)
    public List<QuestHistoryResponse> getQuestHistory(){
        Long playerId = currentPlayerService.getCurrentPlayerId();
        List<Quest> quests = questRepository.findAllByGoal_Player_PlayerIdAndStatusInOrderByDueDateDesc(
                playerId,
                List.of(
                        QuestStatus.COMPLETED,
                        QuestStatus.REJECTED,
                        QuestStatus.MISSED,
                        QuestStatus.CANCELLED
                )
        );
        return  quests.stream().map(this::mapToHistoryResponse).toList();



    }

    private QuestHistoryResponse mapToHistoryResponse(Quest quest) {
        QuestHistoryResponse response = new QuestHistoryResponse();
        response.setQuestId(quest.getQuestId());
        response.setTitle(quest.getTitle());
        response.setDescription(quest.getDescription());
        response.setDifficulty(quest.getDifficulty());
        response.setStatus(quest.getStatus());
        response.setXpReward(quest.getXpReward());
        response.setXpPenalty(quest.getXpPenalty());
        response.setDueDate(quest.getDueDate());
        response.setCompletedAt(quest.getCompletedAt());
       response.setGoalTitle(quest.getGoal().getTitle());
       return response;
    }
}
