package com.crypto.exchange.crypto_exchange_simulator;

public interface UserRepository {

    <S> void save(S newUser);

    Object findAll();

}
