package com.distributedsystems.userSevice.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.distributedsystems.userSevice.entity.User;
import com.distributedsystems.userSevice.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    public User createUser(User user) {
        return repository.save(user);
    }

    public Optional<User> getUserByID(UUID id) {
        return repository.findById(id);
    }

}
