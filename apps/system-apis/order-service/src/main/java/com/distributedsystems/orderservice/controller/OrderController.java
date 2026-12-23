package com.distributedsystems.orderservice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.distributedsystems.orderservice.dto.OrderItemsRequestDto;
import com.distributedsystems.orderservice.service.OrderService;

import lombok.RequiredArgsConstructor;

import java.util.UUID;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    public final OrderService service;

    @GetMapping
    public String getOrders(@RequestParam String param) {
        return new String();
    }

    @PostMapping
    public void createOrders(
            @RequestBody OrderItemsRequestDto request,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        service.createOrders(request, userId);
    }

}
