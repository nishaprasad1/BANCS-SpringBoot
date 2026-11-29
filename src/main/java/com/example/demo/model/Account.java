package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    @Id
    private String accountId;

    @Column(unique = true)
    private String iban;

    private String accountCurrency;

    private String accountType; // SAVINGS or CURRENT

    private String accountStatus; // ACTIVE or INACTIVE

    @OneToOne
    @JoinColumn(name = "cust_id")
    private Customer customer;
}