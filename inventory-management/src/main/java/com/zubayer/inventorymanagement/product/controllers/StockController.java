package com.zubayer.inventorymanagement.product.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

// Local Imports
import com.zubayer.inventorymanagement.product.services.StockService;

@RestController
@RequestMapping(path = "/api/products/stock")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Integer> getStock(@PathVariable Long id) {

        Integer stock = stockService.getStock(id);
        return ResponseEntity.ok(stock);

    }

}
