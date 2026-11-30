
package com.example.demo.controller;

import com.example.demo.model.dto.OrderRequest;
import com.example.demo.producer.OrderProducer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderProducer orderProducer;

    @PostMapping("/enterorder")
    public ResponseEntity<String> enterOrder(
            @RequestBody OrderRequest orderRequest) {

        orderProducer.sendOrder(orderRequest);

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body("Order successfully accepted for processing");
    }
}
