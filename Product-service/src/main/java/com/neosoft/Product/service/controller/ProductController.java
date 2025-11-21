package com.neosoft.Product.service.controller;

import com.neosoft.Product.service.entity.Product;
import com.neosoft.Product.service.model.ProductRequest;
import com.neosoft.Product.service.model.ProductResponse;
import com.neosoft.Product.service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController {
private final ProductService productService;
@GetMapping("/get")
public ResponseEntity<List<Product>> getProducts() {
    List<Product> productList= productService.getAllProduct();
   return new ResponseEntity<List<Product>>(productList,HttpStatus.OK);
}

    @PostMapping("/post")
    public ResponseEntity<Long> addProducts(@RequestBody ProductRequest productRequest) {
        Long id= productService.addProduct(productRequest);
         return new ResponseEntity<>(id, HttpStatus.OK);
    }

    @PutMapping("/reduce-quantity/{id}")
    public ResponseEntity<Long> reduceQuantity(@PathVariable("id") Long productId, @RequestParam Integer quantity) {
     productService.reduceQuantity(productId,quantity);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<ProductResponse> getProductByOrderId(@PathVariable Long orderId) {
        ProductResponse productResponse= productService.getProductByOrderId(orderId);
      return new ResponseEntity<> (productResponse,HttpStatus.OK);
    }
}
