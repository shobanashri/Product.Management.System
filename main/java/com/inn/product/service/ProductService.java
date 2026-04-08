package com.inn.product.service;

import com.inn.product.POJO.Product;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

public interface ProductService {

    public ResponseEntity<String> addNewProduct(Map<String, String> requestMap);

    public ResponseEntity<List<Product>> getAllProduct();

    public ResponseEntity<String> updateProduct(Map<String, String> requestMap);

    public ResponseEntity<String> deleteProduct(int productId);
}
