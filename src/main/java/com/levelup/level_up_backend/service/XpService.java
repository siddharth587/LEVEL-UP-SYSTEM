package com.levelup.level_up_backend.service;

import com.levelup.level_up_backend.entity.Player;
import com.levelup.level_up_backend.entity.Quest;
import com.levelup.level_up_backend.enums.QuestStatus;
import com.levelup.level_up_backend.exception.InvalidQuestStatusException;
import com.levelup.level_up_backend.exception.ResourceNotFoundException;
import com.levelup.level_up_backend.repository.PlayerRepository;
import com.levelup.level_up_backend.repository.QuestRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class XpService {
  private final QuestRepository questRepository;
  private final PlayerRepository playerRepository;
  @Transactional
  public void awardXp(Long questId){
      Quest quest = questRepository.findById(questId).orElseThrow(()->new ResourceNotFoundException("Quest with this ID:"+questId+" not found"));
      if(quest.getStatus()!= QuestStatus.COMPLETED){
          throw new InvalidQuestStatusException("Quest Status is not completed as it is:"+quest.getStatus());
      }

      if(quest.isXpAwarded()){
          throw new InvalidQuestStatusException("Quest reward is already awarded");
      }
      Player player = quest.getGoal().getPlayer();
      Long updatedXp = quest.getXpReward()+player.getTotalXp();
      player.setTotalXp(updatedXp);
      playerRepository.save(player);
      quest.setXpAwarded(true);
      questRepository.save(quest);
  }
}
