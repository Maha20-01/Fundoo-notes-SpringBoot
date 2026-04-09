package com.example.fundoonotes.consumer;

import org.springframework.stereotype.Component;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
@Component
public class MessageConsumer {

    @RabbitListener(queues = "userQueue")
    public void consume(String message) {
        System.out.println("Email Sent: " + message);
    }
}