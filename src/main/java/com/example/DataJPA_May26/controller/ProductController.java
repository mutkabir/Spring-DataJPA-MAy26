package com.example.DataJPA_May26.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.DataJPA_May26.entity.Product;
import com.example.DataJPA_May26.projection.ProductView;
import com.example.DataJPA_May26.service.ProductService;

@RestController
public class ProductController {
	
	@Autowired
	private ProductService service;
	
	@GetMapping("/products")
	public List<Product> getAllProducts() {
		return service.getAllProducts();
	}
	
	@PostMapping("/products")
	public String addProduct(@RequestBody Product product) {
		return service.addProduct(product);
	}
	
	@PostMapping("/products/transaction")
	public Product addProduct(@RequestBody Product product, @RequestParam boolean throwError) {
		return service.createProduct(product, throwError);
	}
	
	@GetMapping("/products/pagination")
	public List<Product> getProductByPaggination(@RequestParam int pageNo, @RequestParam int  pageSize) {
		return service.getProductByPaggination(pageNo, pageSize);
	}
	
	@GetMapping("/products/category")
	public List<ProductView> getProductsByCategory(@RequestParam String category) {
		return service.getProductsByCategory(category);
	}
	

}
