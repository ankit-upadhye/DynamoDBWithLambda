package com.lambda.demo.repo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.lambda.demo.entity.Product;

import jakarta.annotation.PostConstruct;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

@Repository
public class ProductRepo {

	
	private final DynamoDbEnhancedClient dbEnhancedClient;
	private DynamoDbTable<Product> productTable;
	

	public ProductRepo(DynamoDbEnhancedClient dbEnhancedClient) {
		super();
		this.dbEnhancedClient = dbEnhancedClient;
	}
	
	@PostConstruct
	public void init()
	{
		productTable=dbEnhancedClient.table("products",TableSchema.fromBean(Product.class));
	}
	
	public void save(Product prod)
	{
		productTable.putItem(prod);
	}
	
	public List<Product> findAll(){
		List<Product> products=new ArrayList<Product>();
		productTable.scan().items().forEach(p->products.add(p));
		return products;
	}

	public Product findById(int id) {
		Product product=productTable.getItem(r->r.key(k->k.partitionValue(id)));
		return product;
	}
	
}
