package com.levelup.level_up_backend.service;

import com.levelup.level_up_backend.dto.RegisterRequest;
import com.levelup.level_up_backend.entity.Player;
import com.levelup.level_up_backend.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final PlayerRepository playerRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(RegisterRequest request) {
        if (playerRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }
        Player player = new Player();
        player.setUsername(request.getUsername());
        player.setEmail(request.getEmail());
        player.setPassword(passwordEncoder.encode(request.getPassword()));
        playerRepository.save(player);
    }
}
