package com.example.demo.model.dto;

import com.example.demo.model.Order;

import java.math.BigDecimal;

public record CashMovementResponse(
        int cashMvmntId,
        String orderId,
        Integer custId,
        BigDecimal amount,
        String crDrFlag
) {
}
