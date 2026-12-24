package com.levelup.level_up_backend.service;

import com.levelup.level_up_backend.entity.Quest;
import com.levelup.level_up_backend.enums.QuestStatus;
import com.levelup.level_up_backend.exception.InvalidQuestStatusException;
import com.levelup.level_up_backend.exception.ResourceNotFoundException;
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

    public Quest acceptQuest(Long questId){
        Quest quest = getOwnedQuest(questId);
        if(quest.getStatus() == QuestStatus.SUGGESTED){
            quest.setStatus(QuestStatus.ACCEPTED);
            return questRepository.save(quest);
        }
        else{
            throw new InvalidQuestStatusException("Quest cannot be accepted because its current status is: " + quest.getStatus());
        }
    }
    public Quest rejectQuest(Long questId){
        Quest quest = getOwnedQuest(questId);
        if(quest.getStatus() == QuestStatus.SUGGESTED){
            quest.setStatus(QuestStatus.REJECTED);
            return questRepository.save(quest);
        }
        else{
            throw new InvalidQuestStatusException("Quest cannot be rejected because its current status is: " + quest.getStatus());
        }
    }
    @Transactional
    public Quest completeQuest(Long questId){
        Quest quest = getOwnedQuest(questId);
        if(quest.getStatus() == QuestStatus.ACCEPTED){
            quest.setStatus(QuestStatus.COMPLETED);
            quest.setCompletedAt(LocalDateTime.now());
            questRepository.save(quest);
            xpService.awardXp(questId);
            return quest;
        }
        else{
            throw new InvalidQuestStatusException("Quest could not be completed as it's current status:"+quest.getStatus());
        }
    }
    @Transactional
    public Quest cancelQuest(Long questId) {
        Quest quest = getOwnedQuest(questId);

        if (quest.getStatus() == QuestStatus.ACCEPTED) {
            quest.setStatus(QuestStatus.CANCELLED);
            questRepository.save(quest);
            xpService.deductXp(questId);
            return quest;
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
}
