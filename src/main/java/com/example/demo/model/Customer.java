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
public class Customer {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cust_id;


    private String firstName;
    private String lastName;
    private String email;
    private String status;

    @JsonIgnore
    @OneToMany(mappedBy = "customer",
            cascade = CascadeType.ALL)
    private List<Order> orders;

}
