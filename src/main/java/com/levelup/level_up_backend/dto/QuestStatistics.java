package com.levelup.level_up_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuestStatistics {
    private Long totalQuests;
    private Long suggestedQuests;
    private Long acceptedQuests;
    private Long completedQuests;
    private Long rejectedQuests;
    private Long missedQuests;
    private Long cancelledQuests;
}
