package com.example.demo.controller;


import com.example.demo.model.dto.OrderRequest;
import com.example.demo.model.dto.OrderResponse;
import com.example.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/enterorder")
    public ResponseEntity<OrderResponse> enterOrder(@RequestBody OrderRequest orderRequest) {
        OrderResponse orderResponse = orderService.enterorder(orderRequest);
        return new ResponseEntity<>(orderResponse, HttpStatus.CREATED);
    }

}
