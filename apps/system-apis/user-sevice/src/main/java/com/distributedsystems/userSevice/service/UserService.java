package com.distributedsystems.userSevice.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.distributedsystems.userSevice.dto.UserRequestDto;
import com.distributedsystems.userSevice.entity.User;
import com.distributedsystems.userSevice.identity.UserIdentityService;
import com.distributedsystems.userSevice.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final UserIdentityService identityService;

    @Transactional
    public User createUser(UserRequestDto request) {

        if (repository.existsByEmail(request.email())) {
            throw new RuntimeException("Email already registered");
        }

        // Possible problem that may save on the keycloak but dont save in the DB with
        // somenthing went wrong in the way
        String identityId = identityService.createUser(request);

        try {

            User user = new User();

            user.setKeycloakId(identityId);
            user.setUserName(request.userName());
            user.setEmail(request.email());

            return repository.save(user);

        } catch (RuntimeException exception) {
            identityService.deleteUser(identityId);

            throw exception;
        }
    }

    public Optional<User> getUserByID(UUID id) {
        return repository.findById(id);
    }

}
