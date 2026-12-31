package com.levelup.level_up_backend.repository;

import com.levelup.level_up_backend.entity.XPTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface XPTransactionRepository extends JpaRepository<XPTransaction,Long> {
    List<XPTransaction> findAllByQuest_QuestIdIn(Collection<Long> questIds);
    List<XPTransaction> findAllByPlayer_PlayerIdOrderByCreatedAtDesc(Long playerId);
}
