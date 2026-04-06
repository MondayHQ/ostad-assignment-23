package com.zubayer.inventorymanagement.product.services;

import java.util.Optional;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// Local Imports
import com.zubayer.inventorymanagement.product.models.Product;
import com.zubayer.inventorymanagement.exceptions.ProductNotFoundException;
import com.zubayer.inventorymanagement.product.repositories.ProductRepository;

@Service
@RequiredArgsConstructor
public class StockService {

    private final ProductRepository productRepository;

    public Integer getStock(Long productId) {

        Optional<Product> product = productRepository.findById(productId);

        if (product.isEmpty()) {
            throw new ProductNotFoundException("Product not found");
        }

        return product.get().getQuantity();

    }

}
