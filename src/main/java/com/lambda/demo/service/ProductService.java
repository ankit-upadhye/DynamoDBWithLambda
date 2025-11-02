package com.lambda.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.lambda.demo.entity.Product;
import com.lambda.demo.repo.ProductRepo;


@Service
public class ProductService {

	private final ProductRepo productRepo;
	
	public ProductService(ProductRepo productRepo) {
		super();
		this.productRepo = productRepo;
	}

	
	public List<Product> getProducts(){
		return productRepo.findAll();
	}
	
	public Product getProduct(int id){
		return productRepo.findById(id);
	}
	
	public int addProduct(Product prod) {
		int id=(int) (Math.random()*100);
		prod.setProductId(id);
		productRepo.save(prod);
		return id;
	}
}
