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
@Table(name = "SECURITY_MOVEMENT")

public class SecurityMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Sec_Mvmnt_Id;

    private BigDecimal Quantity;

    @OneToOne(cascade = CascadeType.ALL)
    private Order order;

    private String CR_DR_FLAG;

    @ManyToOne(cascade = CascadeType.ALL)
    private Customer Customer;
}


