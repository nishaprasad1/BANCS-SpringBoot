package com.example.demo.model;



import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "Security_Position")
@IdClass(SecurityPositionId.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SecurityPosition {

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cust_id")
    private Customer customer;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "instrmnt_id")
    private Instrument instrument;

    private BigDecimal QTY;
}