package com.example.demo.model.dto;

public record CustomerResponse(

        int cust_id,

        String firstName,

        String lastName,

        String email,

        String status,

        String iban,

        String accountType,

        String accountCurrency

) {
}
