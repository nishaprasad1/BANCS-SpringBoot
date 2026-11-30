
package com.example.demo.consumer;

import com.example.demo.model.dto.OrderRequest;
import com.example.demo.model.dto.OrderResponse;
import com.example.demo.service.OrderService;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    private final OrderService orderService;

    public OrderConsumer(OrderService orderService) {
        this.orderService = orderService;
    }

    @KafkaListener(
            topics = "order-topic",
            groupId = "order-group"
    )
    public void consumeOrder(OrderRequest orderRequest) {

        System.out.println("Order received from Kafka");

        OrderResponse response =
                orderService.enterorder(orderRequest);

        System.out.println(
                "Order successfully saved. Order ID: "
                        + response.orderId()
        );
    }
}
