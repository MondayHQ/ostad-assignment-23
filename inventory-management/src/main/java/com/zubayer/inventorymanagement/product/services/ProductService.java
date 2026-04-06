package com.zubayer.inventorymanagement.product.services;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// Local Imports
import com.zubayer.inventorymanagement.product.models.Product;
import com.zubayer.inventorymanagement.product.dto.ProductRequest;
import com.zubayer.inventorymanagement.product.dto.ProductResponse;
import com.zubayer.inventorymanagement.exceptions.ProductNotFoundException;
import com.zubayer.inventorymanagement.product.repositories.ProductRepository;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ProductResponse createProduct(ProductRequest productRequest) {

        Product product = Product.builder()
                .name(productRequest.getName())
                .quantity(productRequest.getQuantity())
                .build();

        Product savedProduct = productRepository.save(product);

        return ProductResponse.builder()
                .id(savedProduct.getId())
                .name(savedProduct.getName())
                .quantity(savedProduct.getQuantity())
                .build();

    }

    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();

        return products.stream().map(product -> {
            return ProductResponse.builder()
                    .id(product.getId())
                    .name(product.getName())
                    .quantity(product.getQuantity())
                    .build();
        }).toList();

    }

    public ProductResponse getProductById(Long id) {

        Optional<Product> product = productRepository.findById(id);

        if (product.isEmpty()) {
            throw new ProductNotFoundException("Product not found");
        }

        return ProductResponse.builder()
                .id(product.get().getId())
                .name(product.get().getName())
                .quantity(product.get().getQuantity())
                .build();

    }

}
