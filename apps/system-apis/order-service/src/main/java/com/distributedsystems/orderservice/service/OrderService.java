package com.distributedsystems.orderservice.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.distributedsystems.orderservice.dto.OrderItemsRequestDto;
import com.distributedsystems.orderservice.entity.Order;
import com.distributedsystems.orderservice.entity.OrderItems;
import com.distributedsystems.orderservice.enums.OrderStatus;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    @Transactional
    public void createOrders(OrderItemsRequestDto request, UUID userId) {
        Order order = new Order();
        order.setUserId(userId);
        order.setStatus(OrderStatus.PENDING);

        // Search for the game on the catalog-service
        // Calculate totalAmount

        // Save Order and obtain your ID

        OrderItems orderItems = new OrderItems();
        orderItems.setOrderId(order.getId());
        orderItems.setGameId(request.game_id());
        orderItems.setQuantity(request.quantity());

        // Save OrderItems
    }
}
