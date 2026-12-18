package com.levelup.level_up_backend.entity;
import com.levelup.level_up_backend.enums.Difficulty;
import com.levelup.level_up_backend.enums.QuestStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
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
    private String title;
    private String description;
    @Enumerated(EnumType.STRING)
    private Difficulty difficulty;
    private Integer xpReward;
    private Integer xpPenalty;
    @Enumerated(EnumType.STRING)
    private QuestStatus status;
    private boolean xpAwarded = false;
    private boolean xpPenaltyApplied = false;
    @NotNull
    @Column(nullable = false)
    @FutureOrPresent
    private LocalDate dueDate;
    private LocalDateTime completedAt;
    @ManyToOne
    @JoinColumn(name = "goal_id")
    private Goal goal;

}
