package com.levelup.level_up_backend.service;

import com.levelup.level_up_backend.entity.Quest;
import com.levelup.level_up_backend.enums.QuestStatus;
import com.levelup.level_up_backend.exception.InvalidQuestStatusException;
import com.levelup.level_up_backend.exception.ResourceNotFoundException;
import com.levelup.level_up_backend.repository.QuestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor // generate constructor for all final fields
public class QuestService {
    private final QuestRepository questRepository;

    public Quest acceptQuest(Long questId){
        Quest quest = questRepository.findById(questId).orElseThrow(()-> new ResourceNotFoundException("Quest not found with ID:"+questId));
        if(quest.getStatus() == QuestStatus.SUGGESTED){
            quest.setStatus(QuestStatus.ACCEPTED);
            return questRepository.save(quest);
        }
        else{
            throw new InvalidQuestStatusException("Quest cannot be accepted because its current status is: " + quest.getStatus());
        }
    }
    public Quest rejectQuest(Long questId){
        Quest quest = questRepository.findById(questId).orElseThrow(()-> new ResourceNotFoundException("Quest not found with ID:"+questId));
        if(quest.getStatus() == QuestStatus.SUGGESTED){
            quest.setStatus(QuestStatus.REJECTED);
            return questRepository.save(quest);
        }
        else{
            throw new InvalidQuestStatusException("Quest cannot be rejected because its current status is: " + quest.getStatus());
        }
    }
    public Quest completeQuest(Long questId){
        Quest quest = questRepository.findById(questId).orElseThrow(()-> new ResourceNotFoundException("Quest not found with ID:"+questId));
        if(quest.getStatus() == QuestStatus.ACCEPTED){
            quest.setStatus(QuestStatus.COMPLETED);
            quest.setCompletedAt(LocalDateTime.now());
            return questRepository.save(quest);
        }
        else{
            throw new InvalidQuestStatusException("Quest could not be completed as it's current status:"+quest.getStatus());
        }
    }
    public Quest cancelQuest(Long questId){
        Quest quest = questRepository.findById(questId).orElseThrow(()-> new ResourceNotFoundException("Quest not found with ID:"+questId));
        if(quest.getStatus()==QuestStatus.ACCEPTED){
            quest.setStatus(QuestStatus.CANCELLED);
            return questRepository.save(quest);
        }
        else{
            throw new InvalidQuestStatusException("Quest could not be cancelled as it's current status:"+quest.getStatus());
        }
    }
    public void markOverdueQuestsAsMissed(){
        List<Quest> quest = questRepository.findByStatus(QuestStatus.ACCEPTED);
        for(int i=0;i<quest.size();i++){
            if(quest.get(i).getDueDate()!=null  && quest.get(i).getDueDate().isBefore(LocalDate.now())){
                quest.get(i).setStatus(QuestStatus.MISSED);
                questRepository.save(quest.get(i));
            }
        }
    }
}
