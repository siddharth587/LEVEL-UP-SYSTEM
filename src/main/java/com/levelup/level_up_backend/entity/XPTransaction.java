package com.levelup.level_up_backend.entity;

import com.levelup.level_up_backend.enums.TransactionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class XPTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;
    private Integer xpAmount;
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;
    private String reason;
    private LocalDateTime createdAt;
    @ManyToOne(optional = false)
    @JoinColumn(name = "player_id",nullable = false)
    private Player player;
    @ManyToOne
    @JoinColumn(name = "quest_id")
    private Quest quest;
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
