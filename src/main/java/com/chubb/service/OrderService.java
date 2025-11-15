package com.chubb.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chubb.repo.OrderRepo;
import com.chubb.request.Order;

import lombok.extern.slf4j.Slf4j;


@Service
@Slf4j
public class OrderService //to implement business logic
{
	@Autowired
	OrderRepo orderrepo;
	
	public Order insertOrder(Order order) 
	{
//		order.setTotalAmount(order.getPrice()*order.getQuantity());
//		System.out.println(order);
	
//		log.debug(order.toString());
		return orderrepo.save(order);
	}
	
	public Order getOrderById(Integer id) {
		return orderrepo.findById(id).orElse(null);
	}

}
