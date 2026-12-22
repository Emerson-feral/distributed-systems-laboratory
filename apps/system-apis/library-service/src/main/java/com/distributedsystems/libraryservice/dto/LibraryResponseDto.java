package com.distributedsystems.libraryservice.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.distributedsystems.libraryservice.enums.AcquisitionType;

public record LibraryResponseDto(UUID gameId, LocalDateTime acquiredAt, AcquisitionType acquisitionType) {

}
