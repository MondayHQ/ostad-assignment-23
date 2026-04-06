package com.zubayer.inventorymanagement.product.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Local Imports
import com.zubayer.inventorymanagement.product.dto.ProductRequest;
import com.zubayer.inventorymanagement.product.dto.ProductResponse;
import com.zubayer.inventorymanagement.product.services.ProductService;

import java.util.List;

@RestController
@RequestMapping(path = "/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest productRequest) {

        ProductResponse productResponse = productService.createProduct(productRequest);
        return new ResponseEntity<>(productResponse, HttpStatus.CREATED);

    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAll() {

        List<ProductResponse> productResponseList = productService.getAllProducts();
        return new ResponseEntity<>(productResponseList, HttpStatus.OK);

    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable Long id) {

        ProductResponse productResponse = productService.getProductById(id);
        return new ResponseEntity<>(productResponse, HttpStatus.OK);

    }

}
