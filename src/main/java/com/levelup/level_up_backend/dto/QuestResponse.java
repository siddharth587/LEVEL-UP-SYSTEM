package com.levelup.level_up_backend.dto;

import com.levelup.level_up_backend.enums.Difficulty;
import com.levelup.level_up_backend.enums.QuestStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuestResponse {
    private Long questId;
    private String title;
    private String description;
    private Difficulty difficulty;
    private Integer xpReward;
    private Integer xpPenalty;
    private QuestStatus status;
    private LocalDate dueDate;
    private LocalDateTime completedAt;
}
