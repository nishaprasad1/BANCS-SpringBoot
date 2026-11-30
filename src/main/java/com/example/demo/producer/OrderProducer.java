
package com.example.demo.producer;

import com.example.demo.model.dto.OrderRequest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, OrderRequest> kafkaTemplate;

    public OrderProducer(
            KafkaTemplate<String, OrderRequest> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(OrderRequest orderRequest) {

        try {
            kafkaTemplate.send(
                    "order-topic",
                    String.valueOf(orderRequest.cust_id()),
                    orderRequest
            ).get(10, TimeUnit.SECONDS);

            System.out.println("Order successfully published to Kafka");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                    "Interrupted while publishing order", e);

        } catch (ExecutionException | TimeoutException e) {
            throw new IllegalStateException(
                    "Failed to publish order to Kafka", e);
        }
    }
}
