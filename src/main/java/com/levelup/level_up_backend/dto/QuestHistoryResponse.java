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
public class QuestHistoryResponse {
    private Long questId;
    private String title;
    private String description;
    private Difficulty difficulty;
    private QuestStatus status;
    private Integer xpReward;
    private Integer xpPenalty;
    private LocalDate dueDate;
    private LocalDateTime completedAt;
    private String goalTitle;
}
