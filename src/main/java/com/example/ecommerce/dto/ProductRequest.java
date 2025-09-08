package com.example.ecommerce.dto;


import jakarta.validation.constraints.*;
import java.math.BigDecimal;


public class ProductRequest {


@NotBlank
private String name;


private String description;


@NotNull
@PositiveOrZero
private BigDecimal price;


@NotNull
@Min(0)
private Integer quantity;


// getters & setters
public String getName() { return name; }
public void setName(String name) { this.name = name; }


public String getDescription() { return description; }
public void setDescription(String description) { this.description = description; }


public BigDecimal getPrice() { return price; }
public void setPrice(BigDecimal price) { this.price = price; }


public Integer getQuantity() { return quantity; }
public void setQuantity(Integer quantity) { this.quantity = quantity; }
}