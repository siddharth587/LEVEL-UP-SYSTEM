package com.levelup.level_up_backend.service;

import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class CurrentPlayerService {
    public Long getCurrentPlayerId() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("User is not authenticated");
        }
        String playerId = (String) authentication.getPrincipal();
        Long id = Long.parseLong(playerId);
        return id;
    }
}
