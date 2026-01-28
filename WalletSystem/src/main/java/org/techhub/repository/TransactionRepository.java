package org.techhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.techhub.entity.Transaction;

import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    Optional<Transaction> findByIdempotencyKey(String key);
}
