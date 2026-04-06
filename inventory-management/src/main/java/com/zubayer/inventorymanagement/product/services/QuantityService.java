package com.zubayer.inventorymanagement.product.services;

import java.util.Optional;

import lombok.RequiredArgsConstructor;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

// Local Imports
import com.zubayer.inventorymanagement.product.models.Product;
import com.zubayer.inventorymanagement.enums.ProductQuantityAction;
import com.zubayer.inventorymanagement.exceptions.InvalidActionException;
import com.zubayer.inventorymanagement.product.dto.ProductQuantityRequest;
import com.zubayer.inventorymanagement.product.dto.ProductQuantityResponse;
import com.zubayer.inventorymanagement.exceptions.ProductNotFoundException;
import com.zubayer.inventorymanagement.product.repositories.ProductRepository;

@Service
@RequiredArgsConstructor
public class QuantityService {

    private final ProductRepository productRepository;

    @Transactional
    public ProductQuantityResponse updateQuantity(String action, ProductQuantityRequest productQuantityRequest) {

        if (!ProductQuantityAction.isValidAction(action)) {
            throw new InvalidActionException("Invalid action");
        }

        Long productId = productQuantityRequest.getId();

        Optional<Product> product = productRepository.findById(productId);

        if (product.isEmpty()) {
            throw new ProductNotFoundException("Product not found");
        }

        Integer previousQuantity = product.get().getQuantity();
        Integer updateQuantity = productQuantityRequest.getQuantity();

        Integer newQuantity = action.equalsIgnoreCase(ProductQuantityAction.ADD.toString()) ?
                previousQuantity + updateQuantity
                :
                Math.max(0, previousQuantity - updateQuantity);

        product.get().setQuantity(newQuantity);

        return ProductQuantityResponse.builder()
                .id(productId)
                .quantity(newQuantity)
                .build();

    }

}
