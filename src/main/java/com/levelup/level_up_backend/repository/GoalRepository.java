package com.levelup.level_up_backend.repository;

import com.levelup.level_up_backend.entity.Goal;
import com.levelup.level_up_backend.enums.GoalStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GoalRepository extends JpaRepository<Goal,Long> {
    Optional<Goal> findByGoalIdAndPlayer_PlayerId(Long goalId, Long playerId);
    List<Goal> findAllByPlayer_PlayerId(Long playerId);
    long countByPlayer_PlayerId(Long playerId);

    long countByPlayer_PlayerIdAndStatus(
            Long playerId,
            GoalStatus status
    );
}
