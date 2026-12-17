package com.distributedsystems.userSevice.dto;

import jakarta.validation.constraints.NotBlank;

public record UserRequestDto(
                @NotBlank String userName,
                @NotBlank String email,
                @NotBlank String password) {
}
