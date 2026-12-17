package com.distributedsystems.userSevice.dto;

import java.util.UUID;

public record UserResponseDto(UUID id, String userName, String email) {
}
