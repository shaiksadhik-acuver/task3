package com.sadhik.avro_producer.controller;


import com.sadhik.avro_producer.dto.Order;
import com.sadhik.avro_producer.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    public OrderService orderService;

    @PostMapping("/create")
    public ResponseEntity<String> createOrderEvent(@RequestBody Order order) {

        orderService.createOrderEvent(order);

        return new ResponseEntity<>("Order Created Successfully", HttpStatus.OK);


    }
}
