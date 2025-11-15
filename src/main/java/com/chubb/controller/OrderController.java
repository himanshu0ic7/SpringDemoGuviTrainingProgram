package com.chubb.controller;

import com.chubb.request.Order;
import com.chubb.service.OrderService;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class OrderController {

	 
    @Autowired
    OrderService service;

    @GetMapping("/order/{id}")
    public Order getOrder(@PathVariable Integer id) {
//        return "hello";
    	return service.getOrderById(id);
    }

    @PostMapping("/order")
    public Order saveOrder(@Valid @RequestBody Order order) {
        log.debug("Debug log: logger added");
    	return service.insertOrder(order);
    }
}
