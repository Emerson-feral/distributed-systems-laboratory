package com.distributedsystems.catalogservice.controller;

import org.springframework.web.bind.annotation.RestController;

import com.distributedsystems.catalogservice.entity.Game;
import com.distributedsystems.catalogservice.service.GameService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/catalog")
@RequiredArgsConstructor
public class GameController {

    private final GameService service;

    @PostMapping
    public Game saveCatalog(@RequestBody Game game) {

        return service.saveCatalog(game);
    }

    @GetMapping
    public String getMethodName() {
        return "Works";
    }

}
