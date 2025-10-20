// File: src/main/java/.../repos/TransactionRepository.java
package com.crypto.exchange.crypto_exchange_simulator.repos;

import com.crypto.exchange.crypto_exchange_simulator.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}