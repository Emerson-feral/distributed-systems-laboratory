package com.distributedsystems.libraryservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record LibraryRequestDto(
        @NotNull UUID userId,
        @NotNull UUID gameId,
        @NotBlank String acquisitionType) {

}
