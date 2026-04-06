package com.zubayer.inventorymanagement.product.repositories;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

// Local Imports
import com.zubayer.inventorymanagement.product.models.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {}
