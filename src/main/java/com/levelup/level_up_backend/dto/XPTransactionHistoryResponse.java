package com.levelup.level_up_backend.dto;

import com.levelup.level_up_backend.enums.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class XPTransactionHistoryResponse {
    private Long transactionId;
    private Integer xpAmount;
    private TransactionType transactionType;
    private String reason;
    private LocalDateTime createdAt;
    private Long questId;
    private String questTitle;
}
