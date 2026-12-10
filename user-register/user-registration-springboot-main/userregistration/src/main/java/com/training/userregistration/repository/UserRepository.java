package com.training.userregistration.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.training.userregistration.model.User;

public interface UserRepository extends MongoRepository<User, Long> {
    Optional<User> findByEmailIgnoreCase(String email);
}
