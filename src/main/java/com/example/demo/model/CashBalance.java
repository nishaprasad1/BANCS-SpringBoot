package com.example.demo.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "Cash_Balance")
@IdClass(CashBalanceId.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CashBalance {

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id")
    private Account account;

    @Id
    private String accountCurrency;

    private BigDecimal amount;
}