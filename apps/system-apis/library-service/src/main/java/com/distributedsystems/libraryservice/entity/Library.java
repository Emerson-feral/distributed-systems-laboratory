package com.distributedsystems.libraryservice.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import com.distributedsystems.libraryservice.enums.AcquisitionType;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = { "user_id", "game_id" })
})
public class Library {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private UUID gameId;

    private UUID userId;

    @CreationTimestamp
    @JsonFormat(pattern = "dd/MM/yy HH:mm:ss")
    private LocalDateTime acquiredAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AcquisitionType acquisitionType;

}
