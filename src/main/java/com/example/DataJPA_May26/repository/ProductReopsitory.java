package com.example.DataJPA_May26.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.DataJPA_May26.entity.Product;
import com.example.DataJPA_May26.projection.ProductView;

@Repository
public interface ProductReopsitory extends JpaRepository<Product, Integer> {
	
	//Naming Rules:	findBy + Properties + Condition
	
	//List<Product>findByName(String name);
	//List<Product>findByPricelessThan(Double price);
	//Product findfristByPriceDesc(Double price);
	//projection
	List<ProductView> findByCategory(String category);
	//select name, price from products where category = 'Electronics';

}
