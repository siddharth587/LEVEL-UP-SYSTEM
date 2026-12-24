package com.levelup.level_up_backend.entity;
import com.levelup.level_up_backend.enums.Difficulty;
import com.levelup.level_up_backend.enums.QuestStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Quest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long questId;
    @NotBlank
    @Column(nullable = false)
    private String title;
    private String description;
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Difficulty difficulty;
    @NotNull
    @PositiveOrZero
    @Column(nullable = false)
    private Integer xpReward;
    @NotNull
    @PositiveOrZero
    @Column(nullable = false)
    private Integer xpPenalty;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestStatus status = QuestStatus.SUGGESTED;
    private boolean xpAwarded = false;
    private boolean xpPenaltyApplied = false;
    @NotNull
    @Column(nullable = false)
    @FutureOrPresent
    private LocalDate dueDate;
    private LocalDateTime completedAt;
    @ManyToOne(optional = false)
    @JoinColumn(name = "goal_id",nullable = false)
    private Goal goal;

}
