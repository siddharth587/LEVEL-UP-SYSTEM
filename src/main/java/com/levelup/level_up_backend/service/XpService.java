package com.levelup.level_up_backend.service;
import com.levelup.level_up_backend.dto.XPTransactionHistoryResponse;
import com.levelup.level_up_backend.entity.XPTransaction;
import com.levelup.level_up_backend.enums.HunterRank;
import com.levelup.level_up_backend.entity.Player;
import com.levelup.level_up_backend.entity.Quest;
import com.levelup.level_up_backend.enums.QuestStatus;
import com.levelup.level_up_backend.enums.TransactionType;
import com.levelup.level_up_backend.exception.InvalidQuestStatusException;
import com.levelup.level_up_backend.exception.ResourceNotFoundException;
import com.levelup.level_up_backend.repository.PlayerRepository;
import com.levelup.level_up_backend.repository.QuestRepository;
import com.levelup.level_up_backend.repository.XPTransactionRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class XpService {
  private final QuestRepository questRepository;
  private final PlayerRepository playerRepository;
  private final XPTransactionRepository xpTransactionRepository;
    private final CurrentPlayerService currentPlayerService;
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

      updatePlayerProgress(player);
      playerRepository.save(player);

      quest.setXpAwarded(true);
      questRepository.save(quest);
      XPTransaction transaction = new XPTransaction();
      transaction.setXpAmount(quest.getXpReward());
      transaction.setTransactionType(TransactionType.REWARD);
      transaction.setReason("Quest Completed");
      transaction.setPlayer(player);
      transaction.setQuest(quest);
      xpTransactionRepository.save(transaction);

  }
    @Transactional
    public void deductXp(Long questId) {
        Quest quest = questRepository.findById(questId).orElseThrow(()->new ResourceNotFoundException("Quest with this ID:"+questId+" not found"));
        if(quest.getStatus()!=QuestStatus.MISSED && quest.getStatus()!=QuestStatus.CANCELLED){
            throw new InvalidQuestStatusException("Quest must be MISSED or CANCELLED to apply a penalty. Current status: "
                    + quest.getStatus());
        }
        if(quest.isXpPenaltyApplied()){
            throw new InvalidQuestStatusException("Quest penalty has already been applied");
        }
        Player player = quest.getGoal().getPlayer();
        Long oldXp = player.getTotalXp();
        Long updatedXp = Math.max(
                0L,
                player.getTotalXp() - quest.getXpPenalty()
        );

        Long actualDeduction = oldXp - updatedXp;
        player.setTotalXp(updatedXp);

        updatePlayerProgress(player);
        playerRepository.save(player);

        quest.setXpPenaltyApplied(true);
        questRepository.save(quest);
        if (actualDeduction > 0) {
            XPTransaction transaction = new XPTransaction();
            transaction.setXpAmount(-actualDeduction.intValue());
            transaction.setTransactionType(TransactionType.PENALTY);
            transaction.setReason("Quest Penalty");
            transaction.setPlayer(player);
            transaction.setQuest(quest);
            xpTransactionRepository.save(transaction);
        }
    }
    private void updateHunterRank(Player player) {
        int level = player.getCurrentLevel();
        if (level >= 1 && level <= 10) {
            player.setHunterRank(HunterRank.F);
        } else if (level>=11 && level<=20) {
            player.setHunterRank(HunterRank.E);
        }
        else if(level>=21 && level<=30){
            player.setHunterRank(HunterRank.D);
        }
        else if(level>=31 && level<=40){
            player.setHunterRank(HunterRank.C);
        }
        else if(level>=41 && level<=60){
            player.setHunterRank(HunterRank.B);
        }
        else if(level>=61 && level<=100){
            player.setHunterRank(HunterRank.A);
        }
        else if(level>=101 && level<=200){
            player.setHunterRank(HunterRank.S);
        }

    }
    private void updatePlayerProgress(Player player) {
        long xp=player.getTotalXp();
        int level=1;
        long requiredXp = 100L * level + 25L * level * level;
        while(xp>=requiredXp){
            level++;
            requiredXp = 100L * level + 25L * level * level;
        }
        player.setCurrentLevel(level);
        updateHunterRank(player);
    }
    @Transactional(readOnly = true)
    public List<XPTransactionHistoryResponse> getXpHistory() {

        Long playerId = currentPlayerService.getCurrentPlayerId();

        List<XPTransaction> transactions =
                xpTransactionRepository
                        .findAllByPlayer_PlayerIdOrderByCreatedAtDesc(playerId);

        return transactions.stream()
                .map(this::mapToHistoryResponse)
                .toList();
    }

    private XPTransactionHistoryResponse mapToHistoryResponse(XPTransaction transaction) {

        XPTransactionHistoryResponse response = new XPTransactionHistoryResponse();

        response.setTransactionId(transaction.getTransactionId());
        response.setXpAmount(transaction.getXpAmount());
        response.setTransactionType(transaction.getTransactionType());
        response.setReason(transaction.getReason());
        response.setCreatedAt(transaction.getCreatedAt());

        if (transaction.getQuest() != null) {
            response.setQuestId(transaction.getQuest().getQuestId());
            response.setQuestTitle(transaction.getQuest().getTitle());
        }

        return response;
    }

}
