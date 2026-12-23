package com.levelup.level_up_backend.repository;

import com.levelup.level_up_backend.entity.Quest;
import com.levelup.level_up_backend.enums.QuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface QuestRepository extends JpaRepository<Quest,Long> {
    List<Quest> findByStatus(QuestStatus status);
    List<Quest> findByStatusAndDueDateBefore(QuestStatus status , LocalDate dueDate);
    List<Quest> findAllByGoal_GoalId(Long goalId);
}
