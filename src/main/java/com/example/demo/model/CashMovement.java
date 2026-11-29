package com.example.demo.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "CASH_MOVEMENT")
public class CashMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Cash_Mvmnt_Id;

    private BigDecimal Amount;

    @OneToOne(cascade = CascadeType.ALL)
    private Order order;

    private String CR_DR_FLAG;

    @ManyToOne(cascade = CascadeType.ALL)
    private Customer Customer;


}
