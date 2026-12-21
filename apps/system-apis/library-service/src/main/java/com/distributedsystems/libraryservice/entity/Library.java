package com.distributedsystems.libraryservice.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Library {

    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    UUID gameId;

    UUID userId;

    @CreationTimestamp
    @JsonFormat(pattern = "dd/MM/yy HH:mm:ss")
    LocalDateTime acquiredAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    String acquisitionType;

}
