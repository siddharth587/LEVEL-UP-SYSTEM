package com.levelup.level_up_backend.service;

import com.levelup.level_up_backend.entity.Quest;
import com.levelup.level_up_backend.enums.QuestStatus;
import com.levelup.level_up_backend.exception.InvalidQuestStatusException;
import com.levelup.level_up_backend.exception.ResourceNotFoundException;
import com.levelup.level_up_backend.repository.QuestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
}
