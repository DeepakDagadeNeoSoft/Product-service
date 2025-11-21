package com.neosoft.Product.service.service;

import com.neosoft.Product.service.entity.Product;
import com.neosoft.Product.service.exception.ProductServiceException;
import com.neosoft.Product.service.model.ProductRequest;
import com.neosoft.Product.service.model.ProductResponse;
import com.neosoft.Product.service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public List<Product> getAllProduct() {

       return productRepository.findAll();

    }

    @Override
    public Long addProduct(ProductRequest productRequest) {
        Product product=Product.builder().name(productRequest.getName()).price(productRequest.getPrice()).quantity(23).build();
       Product dbProduct= productRepository.save(product);

        return dbProduct.getId();
    }

    @Override
    public void reduceQuantity(Long productId, Integer quantity) {
        log.info("Method call for reducr questity");
       Product product= productRepository.findById(productId).orElseThrow(()-> new ProductServiceException("Product not found","NOTFOUND"));
   if(product.getQuantity()< quantity){
       throw new ProductServiceException("Inffucient quantity present ","NOTFOUND");
   }

   product.setQuantity(product.getQuantity()-quantity);
   productRepository.save(product);
        log.info("Quentity reduce sucessfully");
    }

    @Override
    public ProductResponse getProductByOrderId(Long orderId) {
        log.info("Method call for reducr questity");
        Product product= productRepository.findById(orderId).orElseThrow(()-> new ProductServiceException("Product not found","NOTFOUND"));
        ProductResponse productResponse=ProductResponse.builder().
                id(product.getId()).name(product.getName()).price(product.getPrice()).
                 description(product.getDescription()).build();
        return productResponse;
    }
}
