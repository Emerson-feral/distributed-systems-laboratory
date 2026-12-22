package com.distributedsystems.libraryservice.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.distributedsystems.libraryservice.entity.Library;
import java.util.List;

public interface LibraryRepository extends JpaRepository<Library, UUID> {
    List<Library> findByUserId(UUID userId);

    Boolean existsByUserIdAndGameId(UUID userId, UUID gameId);
}
