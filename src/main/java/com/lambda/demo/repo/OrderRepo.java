package com.lambda.demo.repo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.lambda.demo.entity.Order;

import jakarta.annotation.PostConstruct;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

@Repository
public class OrderRepo {

	private final DynamoDbEnhancedClient dbEnhancedClient;
	private DynamoDbTable<Order> orderTable;
	
	public OrderRepo(DynamoDbEnhancedClient dbEnhancedClient) {
		super();
		this.dbEnhancedClient = dbEnhancedClient;
	}
	
	@PostConstruct
	public void init()
	{
		orderTable=dbEnhancedClient.table("orders", TableSchema.fromBean(Order.class));
	}
	
	public void save(Order order) {
		orderTable.putItem(order);
	}
	
	public List<Order> findAll() {
		List<Order> orders=new ArrayList<Order>();
		orderTable.scan().items().forEach(o->orders.add(o));
		return orders;
	}
	
	public Order findById(String orderId) {
		Order order=orderTable.getItem(r->r.key(k->k.partitionValue(orderId)));
		return order;
	}
}
