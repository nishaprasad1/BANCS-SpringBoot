package com.example.demo.model.dto;

import java.math.BigDecimal;

public record SecurityPositionResponse(
        Integer custId,
        Integer instrumentId,
        String isin,
        String shrtName,
        BigDecimal quantity
) {
}