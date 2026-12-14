package com.distributedsystems.userSevice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.distributedsystems.userSevice.entity.User;
import com.distributedsystems.userSevice.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public Optional<User> getUserByID(@PathVariable UUID id) {
        return userService.getUserByID(id);
    }

    @PostMapping
    private User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }
}
