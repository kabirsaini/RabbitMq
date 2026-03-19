package com.example.OrderService.Producer;


import com.example.OrderService.config.RabbitMQConfig;
import com.example.OrderService.dto.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor //@RequiredArgsConstructor is a Lombok annotation used to automatically generate a constructor

// 👉 Lombok automatically generates:

//public OrderProducer(RabbitTemplate rabbitTemplate) {
//    this.rabbitTemplate = rabbitTemplate;
//}
public class OrderProducer {
    private final RabbitTemplate rabbitTemplate;

    // Publishes to DIRECT EXCHANGE with exact routing key "order.created"
    // Only payment.queue receives this - exact key match required
//    public void sendToDirectExchange(OrderCreatedEvent event) {
//
//        rabbitTemplate.convertAndSend(
//                RabbitMQConfig.DIRECT_EXCHANGE,     // target exchange
//                RabbitMQConfig.DIRECT_ROUTING_KEY,  // exact routing key: "order.created"
//                event                              // message payload
//        );
//    }

    public void sendToTopicExchange(OrderCreatedEvent event,String region){
        String routingKey="order."+region;
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.TOPIC_EXCHANGE,
                routingKey,
                event
        );
    }
}
