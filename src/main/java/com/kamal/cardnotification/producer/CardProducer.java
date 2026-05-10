package com.kamal.cardnotification.producer;

import com.kamal.cardnotification.config.RabbitConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CardProducer {

    private final RabbitTemplate rabbitTemplate;

    public void sendMessage(String message) {
        rabbitTemplate.convertAndSend(RabbitConfig.QUEUE_NAME, message);

        System.out.println("RabbitMQ göndərildi: " + message);
    }
}