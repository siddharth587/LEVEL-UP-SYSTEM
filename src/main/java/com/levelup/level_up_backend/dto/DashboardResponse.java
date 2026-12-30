package com.levelup.level_up_backend.dto;

import lombok.Data;

@Data
public class DashboardResponse {
    private PlayerDashboardInfo player;
    private GoalStatistics goals;
    private QuestStatistics quests;
}
