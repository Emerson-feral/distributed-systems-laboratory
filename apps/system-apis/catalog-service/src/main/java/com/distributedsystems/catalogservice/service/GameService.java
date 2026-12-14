package com.distributedsystems.catalogservice.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.distributedsystems.catalogservice.entity.Game;
import com.distributedsystems.catalogservice.repository.GameRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameRepository repository;

    public Game saveGame(Game game) {
        return repository.save(game);
    }

    public List<Game> getGames() {
        return repository.findAll();
    }

    public Optional<Game> getGameByID(UUID id) {
        return repository.findById(id);
    }
}
