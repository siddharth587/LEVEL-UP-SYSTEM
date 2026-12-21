package com.levelup.level_up_backend.dto;

import com.levelup.level_up_backend.enums.HunterRank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterResponse {
    private Long playerId;
    private String username;
    private String email;
    private Integer currentLevel;
    private HunterRank hunterRank;
}
