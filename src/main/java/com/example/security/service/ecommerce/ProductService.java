package com.example.security.service.ecommerce;

import java.util.List;

import com.example.security.dto.ecommerce.ProductDTO;
import com.example.security.entity.ecommerce.Product;

public interface ProductService {

	List<Product> getAllProduct();
	List<ProductDTO> getAllAvailableProduct();
	List<ProductDTO> getAllAvailableProduct(String searchText);

	// CRUD operations
	Product createProduct(Product product);
	Product getProductById(Integer productId);
	Product updateProduct(Integer productId, Product product);
	void deleteProduct(Integer productId);

}
