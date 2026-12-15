package com.orderhub.mapper;
import com.orderhub.dto.ProductRequest;
import com.orderhub.dto.ProductResponse;
import com.orderhub.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public Product toEntity(ProductRequest request) {
        return new Product(
                request.name(),
                request.price(),
                request.quantity()
        );
    }


    public ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity()
        );
    }
}
