package com.example.paymentservice.consumer;

import com.example.paymentservice.dto.OrderCreatedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RegionConsumer {

    // Triggered when order-service publishes with routingKey = "order.india"
    @RabbitListener(queues = "order.india.queue")
    public void handleIndiaOrder(OrderCreatedEvent event) {

        System.out.println("[TOPIC - INDIA] Received Order: "
                + event.getOrderId());

        System.out.println("[TOPIC - INDIA] Amount: "
                + event.getAmount());

        System.out.println("[TOPIC - INDIA] Applying India regional processing...");
    }

    // Triggered when order-service publishes with routingKey = "order.usa"
    @RabbitListener(queues = "order.usa.queue")
    public void handleUsaOrder(OrderCreatedEvent event) {

        System.out.println("[TOPIC - USA] Received Order: "
                + event.getOrderId());

        System.out.println("[TOPIC - USA] Amount: "
                + event.getAmount());

        System.out.println("[TOPIC - USA] Applying USA regional processing...");
    }
}
