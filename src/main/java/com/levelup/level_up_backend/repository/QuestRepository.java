package com.levelup.level_up_backend.repository;

import com.levelup.level_up_backend.entity.Quest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestRepository extends JpaRepository<Quest,Long> {

}
