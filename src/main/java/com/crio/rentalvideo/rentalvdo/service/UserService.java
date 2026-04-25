package com.crio.rentalvideo.rentalvdo.service;

import java.util.Optional;

import com.crio.rentalvideo.rentalvdo.model.User;

public interface UserService {
    Optional<User> registerUser(String username, String email, String password, String role);
    Optional<User> findByUsername(String username);
}
