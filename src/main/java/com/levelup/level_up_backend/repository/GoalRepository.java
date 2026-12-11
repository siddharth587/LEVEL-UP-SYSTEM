package com.levelup.level_up_backend.repository;

import com.levelup.level_up_backend.entity.Goal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GoalRepository extends JpaRepository<Goal,Long> {

}
