package com.levelup.level_up_backend.dto;

import com.levelup.level_up_backend.enums.Difficulty;
import com.levelup.level_up_backend.enums.GoalCategory;
import com.levelup.level_up_backend.enums.GoalStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GoalResponse {
    private Long goalId;
    private String title;
    private String description;
    private GoalCategory goalCategory;
    private Difficulty difficulty;
    private GoalStatus goalStatus;
    private LocalDate targetDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
