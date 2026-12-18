package com.levelup.level_up_backend.repository;

import com.levelup.level_up_backend.entity.XPTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface XPTransactionRepository extends JpaRepository<XPTransaction,Long> {
}
