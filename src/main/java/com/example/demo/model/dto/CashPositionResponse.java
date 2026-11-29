package com.example.demo.model.dto;

import java.math.BigDecimal;





public record CashPositionResponse(
        Integer custId,
        String accountId,
        String accountCurrency,
        BigDecimal amount
) {
}
