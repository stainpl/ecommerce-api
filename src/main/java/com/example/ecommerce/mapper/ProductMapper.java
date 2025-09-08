package com.example.ecommerce.mapper;


import com.example.ecommerce.dto.ProductRequest;
import com.example.ecommerce.dto.ProductResponse;
import com.example.ecommerce.model.Product;


public class ProductMapper {
public static Product toEntity(ProductRequest r) {
Product p = new Product();
p.setName(r.getName());
p.setDescription(r.getDescription());
p.setPrice(r.getPrice());
p.setQuantity(r.getQuantity());
return p;
}


public static ProductResponse toResponse(Product p) {
ProductResponse r = new ProductResponse();
r.setId(p.getId());
r.setName(p.getName());
r.setDescription(p.getDescription());
r.setPrice(p.getPrice());
r.setQuantity(p.getQuantity());
return r;
}


public static void updateEntity(Product p, ProductRequest r) {
p.setName(r.getName());
p.setDescription(r.getDescription());
p.setPrice(r.getPrice());
p.setQuantity(r.getQuantity());
}
}