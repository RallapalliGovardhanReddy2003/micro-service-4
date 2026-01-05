package com.example.microservice4.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class Ms4Consumer {

    private static final Logger log = LoggerFactory.getLogger(Ms4Consumer.class);

    @RabbitListener(queues = "queue.ms4")
    public void receive(String message) {
        log.info("Received in Microservice-4: {}", message);
    }
}
