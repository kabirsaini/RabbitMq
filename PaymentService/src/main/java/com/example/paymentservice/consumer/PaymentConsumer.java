package com.example.paymentservice.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

import com.example.paymentservice.dto.OrderCreatedEvent;

import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;

@Component
public class PaymentConsumer {


    @RabbitListener(queues = "payment.queue")

    @Retryable(
            retryFor=Exception.class,
            maxAttempts = 3,
            backoff=@Backoff(delay=2000)
    )

    public void processPayment(OrderCreatedEvent event) {

        System.out.println("🔥 [DIRECT] Message Received");

        System.out.println("Order ID: " + event.getOrderId());
        System.out.println("Amount: " + event.getAmount());

        // 💳 Simulate payment logic
        System.out.println("💳 Processing payment...");


        if(event.getAmount()==-1){
            System.out.println("[RETRY] payment failed for Order: "+ event.getOrderId()+ " - retrying...");
            throw new RuntimeException("Payment Failed - invalid amount for order: "+event.getOrderId());
        }

        // Example logic
//        if (event.getAmount() > 0) {
//            System.out.println("✅ Payment successful!");
//        } else {
//            System.out.println("❌ Invalid payment!");
//        }
    }

    @Recover
    public void recover(RuntimeException ex,OrderCreatedEvent event){
        System.out.println("==================================");
        System.out.println("[RECOVER] All 3 Attempts failed for order: "+event.getOrderId());
        System.out.println("[RECOVER] Reason: "+ex.getMessage());
        System.out.println("[RECOVER] Forwarding to DLQ....");
        System.out.println("==================================");
    }

}

