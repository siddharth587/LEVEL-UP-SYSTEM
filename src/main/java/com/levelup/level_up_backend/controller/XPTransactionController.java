package com.levelup.level_up_backend.controller;

import com.levelup.level_up_backend.dto.XPTransactionHistoryResponse;
import com.levelup.level_up_backend.service.XpService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/xp/history")
public class XPTransactionController {
    private final XpService xpService;

    @GetMapping
    public ResponseEntity<List<XPTransactionHistoryResponse>> getXpHistory() {
        return ResponseEntity.ok(xpService.getXpHistory());
    }
}
