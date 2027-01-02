package com.levelup.level_up_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlayerProfileResponse {
    private Long playerId;
    private String username;
    private String email;
    private Long totalXp;
    private Integer currentLevel;
    private String hunterRank;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
