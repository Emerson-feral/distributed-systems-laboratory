package com.distributedsystems.libraryservice.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.RestController;

import com.distributedsystems.libraryservice.dto.LibraryRequestDto;
import com.distributedsystems.libraryservice.dto.LibraryResponseDto;
import com.distributedsystems.libraryservice.entity.Library;
import com.distributedsystems.libraryservice.service.LibraryService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/library")
@RequiredArgsConstructor
public class LibraryController {

    private final LibraryService service;

    @GetMapping
    public ResponseEntity<?> getUserLibrary(@AuthenticationPrincipal Jwt jwt) {
        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(service.getUserLibrary(userId));
    }

    @PostMapping
    public ResponseEntity<LibraryResponseDto> postUserLibrary(@RequestBody LibraryRequestDto request) {

        Library userLibraryResponse = service.postUserLibrary(request);

        LibraryResponseDto response = new LibraryResponseDto(
                userLibraryResponse.getGameId(),
                userLibraryResponse.getAcquiredAt(),
                userLibraryResponse.getAcquisitionType());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

}
