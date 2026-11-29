package com.example.demo.model.dto;

import java.math.BigDecimal;

public record OrderRequest(

        int cust_id,
        String isin,
        String Ordr_typ,
        int amt_qty,
        float price

) {
}
