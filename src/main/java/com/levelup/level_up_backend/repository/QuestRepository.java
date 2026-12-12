package com.levelup.level_up_backend.repository;

import com.levelup.level_up_backend.entity.Quest;
import com.levelup.level_up_backend.enums.QuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestRepository extends JpaRepository<Quest,Long> {
    List<Quest> findByStatus(QuestStatus status);
}
