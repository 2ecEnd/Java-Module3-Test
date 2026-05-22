package com.example.advjavaaltcheckpoint_3.repositories;

import com.example.advjavaaltcheckpoint_3.entities.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByName(String username);
}