package com.example.DataJPA_May26.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.DataJPA_May26.entity.Product;
import com.example.DataJPA_May26.projection.ProductView;
import com.example.DataJPA_May26.repository.ProductReopsitory;

import jakarta.transaction.Transactional;

@Service
public class ProductService {
	
	@Autowired
	private ProductReopsitory repo;
	
	public List<Product> getAllProducts() {
		return repo.findAll(); 
		// select * from products;
	}
	
	public String addProduct(Product product) {
		repo.save(product);
		return "Product added successfully";
	}
	
	public List<Product> getProductByPaggination(int pageNo, int pageSize) {
		Pageable pageable = PageRequest.of(pageNo, pageSize, Sort.by("name").descending());
		Page<Product> page = repo.findAll(pageable);
		return page.getContent();
	}
	
	@Transactional
	public Product createProduct(Product product, boolean throwError) {
		Product savedProduct = repo.save(product);
		if (throwError) {
			throw new RuntimeException("Simulated error to test transaction rollback");
		}
		return savedProduct;
	}
	
	public List<ProductView> getProductsByCategory(String category) {
		return repo.findByCategory(category);
	}

}

