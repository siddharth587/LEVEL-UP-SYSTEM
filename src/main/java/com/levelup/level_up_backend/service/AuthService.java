package com.levelup.level_up_backend.service;

import com.levelup.level_up_backend.dto.LoginRequest;
import com.levelup.level_up_backend.dto.LoginResponse;
import com.levelup.level_up_backend.dto.RegisterRequest;
import com.levelup.level_up_backend.dto.RegisterResponse;
import com.levelup.level_up_backend.entity.Player;
import com.levelup.level_up_backend.exception.EmailAlreadyExistsException;
import com.levelup.level_up_backend.exception.InvalidCredentialsException;
import com.levelup.level_up_backend.exception.ResourceNotFoundException;
import com.levelup.level_up_backend.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final PlayerRepository playerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public RegisterResponse register(RegisterRequest request) {
        if (playerRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException("Invalid Email");
        }
        Player player = new Player();
        player.setUsername(request.getUsername());
        player.setEmail(request.getEmail());
        player.setPassword(passwordEncoder.encode(request.getPassword()));
        Player savedPlayer = playerRepository.save(player);
        RegisterResponse response = new RegisterResponse(
                savedPlayer.getPlayerId(),
                savedPlayer.getUsername(),
                savedPlayer.getEmail(),
                savedPlayer.getCurrentLevel(),
                savedPlayer.getHunterRank()
        );
        return response;
    }
    public LoginResponse login(LoginRequest request){
        Player player = playerRepository.findByEmail(request.getEmail()).orElseThrow(()->new ResourceNotFoundException("Email not found"));
        if(!passwordEncoder.matches(request.getPassword(),player.getPassword())){
            throw new InvalidCredentialsException("Invalid Password");
        }
        String token = jwtService.generateToken(player.getPlayerId());
        LoginResponse response = new LoginResponse(
                 token,
                player.getPlayerId(),
                player.getUsername(),
                player.getCurrentLevel(),
                player.getHunterRank()
        );
        return response;
    }
}
