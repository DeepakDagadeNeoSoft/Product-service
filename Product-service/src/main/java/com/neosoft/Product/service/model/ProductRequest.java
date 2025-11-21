package com.neosoft.Product.service.model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class ProductRequest {
    private Long id;

    private String name;

    private String description;

    private BigDecimal price;

    private Integer quantity;
}
