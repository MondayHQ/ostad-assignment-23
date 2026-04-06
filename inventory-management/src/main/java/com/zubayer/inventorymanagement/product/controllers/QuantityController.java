package com.zubayer.inventorymanagement.product.controllers;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Local Imports
import com.zubayer.inventorymanagement.product.services.QuantityService;
import com.zubayer.inventorymanagement.product.dto.ProductQuantityRequest;
import com.zubayer.inventorymanagement.product.dto.ProductQuantityResponse;

@RestController
@RequestMapping(path = "/api/products/quantity")
public class QuantityController {

    private final QuantityService quantityService;

    public QuantityController(QuantityService quantityService) {
        this.quantityService = quantityService;
    }

    @PostMapping
    public ResponseEntity<ProductQuantityResponse> updateQuantity(
            @RequestParam String action,
            @Valid @RequestBody ProductQuantityRequest productQuantityRequest
    ) {

        ProductQuantityResponse response = quantityService.updateQuantity(action, productQuantityRequest);
        return ResponseEntity.ok(response);

    }

}
