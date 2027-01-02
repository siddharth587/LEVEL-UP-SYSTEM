package com.levelup.level_up_backend.service;

import com.levelup.level_up_backend.dto.PlayerProfileResponse;
import com.levelup.level_up_backend.dto.UpdatePlayerProfileRequest;
import com.levelup.level_up_backend.entity.Player;
import com.levelup.level_up_backend.exception.ResourceNotFoundException;
import com.levelup.level_up_backend.repository.PlayerRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PlayerService {
    private final PlayerRepository playerRepository;
    private final CurrentPlayerService currentPlayerService;
    @Transactional(readOnly = true)
    public PlayerProfileResponse getPlayerProfile(){
        Long playerId = currentPlayerService.getCurrentPlayerId();
        Player player = playerRepository.findById(playerId).orElseThrow(()->new ResourceNotFoundException("Player not found"));
        return new PlayerProfileResponse(
                player.getPlayerId(),
                player.getUsername(),
                player.getEmail(),
                player.getTotalXp(),
                player.getCurrentLevel(),
                player.getHunterRank().name(),
                player.getCreatedAt(),
                player.getUpdatedAt()
        );
    }
    @Transactional
    public PlayerProfileResponse updatePlayerProfile(UpdatePlayerProfileRequest request) {

        Long playerId = currentPlayerService.getCurrentPlayerId();

        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found"));

        if (!player.getEmail().equalsIgnoreCase(request.getEmail())
                && playerRepository.existsByEmailAndPlayerIdNot(
                request.getEmail(), playerId)) {
            throw new IllegalArgumentException("Email is already registered");
        }

        player.setUsername(request.getUsername());
        player.setEmail(request.getEmail());

        Player updatedPlayer = playerRepository.save(player);

        return new PlayerProfileResponse(
                updatedPlayer.getPlayerId(),
                updatedPlayer.getUsername(),
                updatedPlayer.getEmail(),
                updatedPlayer.getTotalXp(),
                updatedPlayer.getCurrentLevel(),
                updatedPlayer.getHunterRank().name(),
                updatedPlayer.getCreatedAt(),
                updatedPlayer.getUpdatedAt()
        );
    }
}
