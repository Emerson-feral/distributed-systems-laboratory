package com.distributedsystems.userSevice.client;

import com.distributedsystems.userSevice.dto.UserRequestDto;

import java.util.List;

import jakarta.ws.rs.core.Response;

import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.distributedsystems.userSevice.identity.UserIdentityService;

@Service
public class KeycloakUserClient implements UserIdentityService {

    private final Keycloak keycloak;

    @Value("${keycloak.realm}")
    private String realm;

    public KeycloakUserClient(Keycloak keycloak) {
        this.keycloak = keycloak;
    }

    public String createUser(UserRequestDto request) {
        UserRepresentation user = new UserRepresentation();

        user.setUsername(request.userName());
        user.setEmail(request.email());
        user.setEnabled(true);
        user.setEmailVerified(false);

        CredentialRepresentation credential = new CredentialRepresentation();

        credential.setType(CredentialRepresentation.PASSWORD);

        credential.setValue(request.password());
        credential.setTemporary(false);

        user.setCredentials(List.of(credential));

        try (Response response = keycloak
                .realm(realm)
                .users()
                .create(user)) {

            if (response.getStatus() == 409) {
                System.out.println("Keycloak retornou: " + response.getStatus());
                System.out.println("Resposta: " + response.readEntity(String.class));

                throw new RuntimeException("User already registered");
            }

            if (response.getStatus() != 201) {
                throw new RuntimeException(
                        "Error when create user on Keycloak");
            }

            String location = response.getHeaderString("Location");

            return location.substring(location.lastIndexOf('/') + 1);
        }
    }

    public void deleteUser(String userId) {
        keycloak.realm(realm).users().get(userId).remove();
    }
}
