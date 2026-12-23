
package com.levelup.level_up_backend.dto;

import com.levelup.level_up_backend.enums.Difficulty;
import com.levelup.level_up_backend.enums.GoalCategory;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateGoalRequest {

    @NotBlank
    private String title;

    private String description;

    @NotNull
    private GoalCategory goalCategory;

    @NotNull
    private Difficulty difficulty;

    @NotNull
    @FutureOrPresent
    private LocalDate targetDate;
}
