package com.sadhik.avro_producer.service;


import com.sadhik.avro_producer.dto.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class OrderService {


    @Value("${topic.name}")
    private String topic;
    
    @Autowired
    public KafkaTemplate<String,Object> kafkaTemplate;

    public void createOrderEvent(Order order) {

        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(topic, order);


        future.whenComplete((result, ex)-> {

            if (ex ==null) {

                System.out.println("Sent message with " + order + " " + result.getRecordMetadata().offset());
            } else {

                System.out.println("Error " + ex.getMessage());

            }

        });
    }
}
