package com.example.flightbooking.repository;

import com.example.flightbooking.entity.User;
import com.example.flightbooking.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByStatus(Status status);

    long countByStatus(Status status);   // ✅ IMPORTANT FIX
}