package com.example.demo.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record OrderResponse(

        String orderId,
        int cust_id,
        String cust_name,
        String isin,
        String shrtName,
        String Ordr_typ,
        int amt_qty,
        float price,
        float ordervalue,
        LocalDate orderDate

) {
}
