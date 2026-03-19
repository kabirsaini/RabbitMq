package com.example.OrderService.Service;

import com.example.OrderService.Producer.OrderProducer;
import com.example.OrderService.dto.OrderCreatedEvent;
import com.example.OrderService.dto.OrderRequest;
import com.example.OrderService.dto.OrderResponse;
import com.example.OrderService.entity.Order;
import com.example.OrderService.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
    public final OrderRepository orderRepository;

    private final OrderRepository repository;
    private final OrderProducer orderProducer;

    public OrderResponse createOrder(OrderRequest dto) {

        // Step 1: Save order to DB
        Order order = new Order();
        order.setProductName(dto.getProductName());
        order.setQuantity(dto.getQuantity());
        order.setPrice(dto.getPrice());
        order.setRegion(dto.getRegion());
        order.setStatus("CREATED");

        Order saved = repository.save(order);

        // Step 2: Build the event payload to send via RabbitMQ
        OrderCreatedEvent event =
                new OrderCreatedEvent(saved.getOrderId(), saved.getPrice());

        // Step 3: Publish to Direct Exchange - exact routing to payment.queue
//        orderProducer.sendToDirectExchange(event);

        orderProducer.sendToTopicExchange(event,dto.getRegion());

        return new OrderResponse(
                saved.getOrderId(),
                saved.getStatus()
        );
    }
}
