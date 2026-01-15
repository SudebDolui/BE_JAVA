package com.mouritech.onlinefooddeliveryapplication.service;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;

import com.mouritech.onlinefooddeliveryapplication.entity.Product;
import com.mouritech.onlinefooddeliveryapplication.exception.ProductNameAlreadyExistsException;
import com.mouritech.onlinefooddeliveryapplication.exception.ProductNotFoundException;



public interface ProductService {


	Product insertProduct(Product newProduct);
	Product showProductById(String prodId) throws ProductNotFoundException;

	List<Product> showAllProducts();

	Product updateProductById(String prodId, Product product) throws ProductNotFoundException;

	void deleteProductById(String prodId) throws ProductNotFoundException;
	ResponseEntity<List<Product>> getAllProductsByCategoryId(String catid);
	ResponseEntity<Product> createProduct(String catid, Product newProduct);
	Product getProductNameBySeller(String catid, String productname) throws ProductNameAlreadyExistsException;


	

}
