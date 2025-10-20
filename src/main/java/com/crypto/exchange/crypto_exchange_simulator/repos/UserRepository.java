package com.crypto.exchange.crypto_exchange_simulator.repos; // This should be your repository package

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.crypto.exchange.crypto_exchange_simulator.model.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // 2. Removed Redundant Method: The save() method is inherited from JpaRepository, so you don't need to write it here.

    // Spring Data JPA automatically creates methods like save(), findById(), findAll(), etc.
    // You can add custom query methods by following a naming convention, like this:
    Optional<User> findByUsername(String username);
}