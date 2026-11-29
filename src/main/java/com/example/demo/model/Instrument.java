package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Instrument {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer instrmntId;

    @Column(unique = true, nullable = false)
    private String isin;

    @Column(nullable = false)
    private String shrtName;

    @Column(nullable = false)
    private String currency;

    @JsonIgnore
    @OneToMany(mappedBy = "instrument",
            cascade = CascadeType.ALL)
    private List<Order> orders;




}
