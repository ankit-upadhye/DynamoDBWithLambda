package com.lambda.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lambda.demo.entity.Order;
import com.lambda.demo.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		super();
		this.orderService = orderService;
	}
	
	@PostMapping
	public ResponseEntity<?> createOrder(@RequestBody Order order){
		String orderId=orderService.createOrder(order);
		return ResponseEntity.status(HttpStatus.CREATED).body("Order with id: "+orderId+ " created.");
	}
	
	@GetMapping
	public ResponseEntity<List<Order>> getOrders(){
		List<Order> orders=orderService.getOrders();
		return ResponseEntity.status(HttpStatus.OK).body(orders);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getOrderById(@PathVariable String id){
		Order order=orderService.getOrderById(id);
		if(order!=null)
		return ResponseEntity.status(HttpStatus.OK).body(order);
		else
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Order not found");
	}
}
