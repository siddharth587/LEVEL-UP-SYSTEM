package com.levelup.level_up_backend.repository;

import com.levelup.level_up_backend.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlayerRepository extends JpaRepository<Player,Long>{
    Optional<Player> findByEmail(String email);
    boolean existsByEmailAndPlayerIdNot(String email, Long playerId);
}
