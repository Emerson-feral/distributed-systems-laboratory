package com.distributedsystems.orderservice.dto;

import java.util.List;

public record OrderRequestDto(List<OrderItemsRequestDto> items) {
}
