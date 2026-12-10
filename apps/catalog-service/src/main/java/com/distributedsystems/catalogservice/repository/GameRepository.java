package com.distributedsystems.catalogservice.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.distributedsystems.catalogservice.entity.Game;

public interface GameRepository extends JpaRepository<Game, UUID> {
}
