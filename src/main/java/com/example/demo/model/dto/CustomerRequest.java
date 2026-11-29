package com.example.demo.model.dto;

public record CustomerRequest(

        String firstName,

        String lastName,

        String email,

        String accountCurrency,

        String accountType

) {}