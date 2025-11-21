package com.neosoft.Product.service.service;

import com.neosoft.Product.service.entity.Product;
import com.neosoft.Product.service.model.ProductRequest;
import com.neosoft.Product.service.model.ProductResponse;

import java.util.List;

public interface ProductService {
    List<Product> getAllProduct();

    Long addProduct(ProductRequest productRequest);

    void reduceQuantity(Long productId, Integer quantity);

    ProductResponse getProductByOrderId(Long orderId);
}
