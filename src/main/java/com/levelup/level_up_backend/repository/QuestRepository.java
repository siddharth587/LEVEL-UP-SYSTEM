package com.levelup.level_up_backend.repository;

import com.levelup.level_up_backend.entity.Quest;
import com.levelup.level_up_backend.enums.QuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface QuestRepository extends JpaRepository<Quest,Long> {
    List<Quest> findByStatus(QuestStatus status);
    List<Quest> findByStatusAndDueDateBefore(QuestStatus status , LocalDate dueDate);
    List<Quest> findAllByGoal_GoalId(Long goalId);
    Optional<Quest> findByQuestIdAndGoal_Player_PlayerId(Long questId, Long playerId);
    List<Quest> findAllByGoal_GoalIdAndGoal_Player_PlayerId(Long goalId, Long playerId);
    long countByGoal_Player_PlayerId(Long playerId);

    long countByGoal_Player_PlayerIdAndStatus(
            Long playerId,
            QuestStatus status
    );
    List<Quest> findAllByGoal_Player_PlayerIdAndStatusInOrderByDueDateDesc(
            Long playerId,
            List<QuestStatus> statuses
    );
}
