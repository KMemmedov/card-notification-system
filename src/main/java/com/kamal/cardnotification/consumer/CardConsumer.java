package com.kamal.cardnotification.consumer;

import com.kamal.cardnotification.config.RabbitConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class CardConsumer {

    @RabbitListener(queues = RabbitConfig.QUEUE_NAME)
    public void receive(String message) {
        System.out.println("RabbitMQ gəldi: " + message);
    }
}