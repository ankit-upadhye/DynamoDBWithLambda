package com.lambda.demo.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.lambda.demo.entity.Order;
import com.lambda.demo.repo.OrderRepo;

@Service
public class OrderService {
	
	private final OrderRepo orderRepo;
	

	public OrderService(OrderRepo orderRepo) {
		super();
		this.orderRepo = orderRepo;
	}

	public String createOrder(Order order) {
		String orderId="or-"+UUID.randomUUID().toString().substring(0, 5);
		order.setOrderId(orderId);
		orderRepo.save(order);
		return orderId;
	}

	public List<Order> getOrders() {
		return orderRepo.findAll();
	}

	public Order getOrderById(String id) {
		Order order=orderRepo.findById(id);
		return order;
	}

}
