package com.rodex.rodex.features.auth.domain;

import java.util.Optional;

public interface UserRepository {

    User save(User user);

    Optional<User> findByEmail(String email);

    Optional<User> findByPhoneNumber(String phoneNumber);
    boolean existsByPhoneNumber(String phoneNumber);


    boolean existsByEmail(String email);

    Optional<User> findById(Long id);

}