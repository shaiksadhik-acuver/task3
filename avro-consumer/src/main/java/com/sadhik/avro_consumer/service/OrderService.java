package com.sadhik.avro_consumer.service;


import com.sadhik.avro_consumer.dto.Order;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @KafkaListener(topics = "${topic.name}", groupId = "order-group")
    public void orderCreateListener(ConsumerRecord<String,Order> order) {

        System.out.println(order.toString() + "customer obj");

    }
}
