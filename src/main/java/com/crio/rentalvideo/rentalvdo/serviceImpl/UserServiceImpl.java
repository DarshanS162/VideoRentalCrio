package com.crio.rentalvideo.rentalvdo.serviceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.crio.rentalvideo.rentalvdo.enums.Role;
import com.crio.rentalvideo.rentalvdo.model.User;
import com.crio.rentalvideo.rentalvdo.repository.UserRepository;
import com.crio.rentalvideo.rentalvdo.service.UserService;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Optional<User> registerUser(String username, String email, String password, String role) {

        // check if user already exists
        if (userRepository.findByUsername(username).isPresent()) {
            return Optional.empty();
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);

        // encode password
        user.setPasswordHash(passwordEncoder.encode(password));

        // set role (default CUSTOMER)
        if (role == null || role.isBlank()) {
            user.setRole(Role.CUSTOMER);
        } else {
            user.setRole(Role.valueOf(role.toUpperCase()));
        }

        return Optional.of(userRepository.save(user));
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

}
