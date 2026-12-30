package com.levelup.level_up_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GoalStatistics {
    private Long totalGoals;
    private Long activeGoals;
    private Long completedGoals;
    private Long pausedGoals;
}
