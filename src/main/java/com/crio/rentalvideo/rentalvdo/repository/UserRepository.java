package com.crio.rentalvideo.rentalvdo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crio.rentalvideo.rentalvdo.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    
}
