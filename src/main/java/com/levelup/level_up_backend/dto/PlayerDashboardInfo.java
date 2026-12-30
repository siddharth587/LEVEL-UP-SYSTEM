package com.levelup.level_up_backend.dto;

import com.levelup.level_up_backend.enums.HunterRank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlayerDashboardInfo {
    private String username;
    private Long totalXp;
    private Integer currentLevel;
    private HunterRank hunterRank;
    private LocalDateTime createdAt;
}
