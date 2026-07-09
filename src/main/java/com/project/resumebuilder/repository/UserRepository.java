package com.project.resumebuilder.repository;

import com.project.resumebuilder.document.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User,String> {
    @Override
    Optional<User> findById(String email);
    boolean existsByEmail(String email);
    Optional<User> findByVerificationToken(String verificationToken);
}
