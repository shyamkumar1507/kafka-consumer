package com.example.consumer;

import com.example.dto.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
    Logger log = LoggerFactory.getLogger(KafkaConsumer.class);

//    @KafkaListener(topics = "my-topic-3", groupId = "consumer-group-3")
//    public void consume(String message) {
//        log.info("Consumed message: " + message);
//    }

    @KafkaListener(topics = "my-topic-4", groupId = "consumer-group-4")
    public void consume(Customer customer) {
        try {
            log.info("Consumed message: " + customer.toString());
        } catch (Exception e) {
            log.error("Error in consume method: " + e.getMessage());
        }

    }
}
