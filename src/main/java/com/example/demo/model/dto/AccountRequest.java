package com.example.demo.model.dto;




public record AccountRequest(
        Integer cust_id,
        String accountCurrency,
        String accountType
) {


}
