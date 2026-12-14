package com.distributedsystems.catalogservice.controller;

import org.springframework.web.bind.annotation.RestController;

import com.distributedsystems.catalogservice.entity.Game;
import com.distributedsystems.catalogservice.service.GameService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/game")
@RequiredArgsConstructor
public class GameController {

    private final GameService service;

    @PostMapping
    public Game saveGame(@RequestBody Game game) {
        return service.saveGame(game);
    }

    @GetMapping
    public List<Game> getGames() {
        return service.getGames();
    }

    @GetMapping("/{id}")
    public Optional<Game> getGameByID(@PathVariable UUID id) {
        return service.getGameByID(id);
    }

}
