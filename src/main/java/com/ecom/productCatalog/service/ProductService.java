package com.ecom.productCatalog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecom.productCatalog.model.Product;
import com.ecom.productCatalog.repository.Productrepository;

@Service
public class ProductService {
	private final Productrepository productrepository;
	
	public ProductService(Productrepository productrepository) {
		this.productrepository=productrepository;
	}
	
	public List<Product> getAllProduct(){
		return productrepository.findAll();
	}
	
	public List<Product>  getProductBycategory(Long categoryId){
		return productrepository.findByCategoryId(categoryId);
	}
}
