package com.example.rabbitmicro;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageListener {

    @RabbitListener(queues = MQConfig.QUEUE)
    public void consumeMessage(CustomMessage message) {
        System.out.println("Received message from RabbitMQ: " + message);
    }
}
