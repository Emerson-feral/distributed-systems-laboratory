package com.distributedsystems.catalogservice.service;

import org.springframework.stereotype.Service;

import com.distributedsystems.catalogservice.entity.Game;
import com.distributedsystems.catalogservice.repository.GameRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameRepository repository;

    public Game saveCatalog(Game game) {

        return repository.save(game);

    }
}
