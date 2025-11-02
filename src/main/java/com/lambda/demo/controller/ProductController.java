package com.lambda.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.lambda.demo.entity.Product;
import com.lambda.demo.service.ProductService;

@RestController
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		super();
		this.productService = productService;
	}
	
	@GetMapping("/products")
	public ResponseEntity<?> getProducts(){
		List<Product> products=productService.getProducts();
		return ResponseEntity.status(HttpStatus.OK).body(products);
	}
	
	@PostMapping("/products")
	public ResponseEntity<?> addProduct(@RequestBody Product prod){
		int id=productService.addProduct(prod);
		return ResponseEntity.status(HttpStatus.CREATED).body("Product with id: "+id+" added.");
	}
	
	@GetMapping("/products/{id}")
	public ResponseEntity<?> getProduct(@PathVariable int id){
		Product prod=productService.getProduct(id);
		if(prod!=null)
		return ResponseEntity.status(HttpStatus.OK).body(prod);
		else
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found.");
	}
}
