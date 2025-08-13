package com.logistics.service;

import com.logistics.model.Product;
import org.springframework.stereotype.Service;


/**
 * Service class that contains the business logic for deciding a product's storage location.
 * This rule engine applies a set of predefined business rules to determine the optimal
 * storage zone for a given product based on its attributes.
 */
@Service
public class StorageRuleEngine {

    /**
     * Decides the storage location for a product based on its type and weight.
     * <p>
     * The rules are applied in a specific order:
     * 1. If the product is "FRAGILE", it is assigned to the fragile zone.
     * 2. If the product is "EXPRESS", it is assigned to the priority processing zone.
     * 3. If the product is considered heavy (weight > 20.0), it goes to the heavy goods zone.
     * 4. Otherwise, it is assigned to the standard storage zone.
     *
     * @param product The product for which to decide the storage location.
     * @return A String representing the assigned storage zone.
     */
    public String decideStorageLocation(Product product) {
        // Rule 1: Check if the product is fragile.
        if ("FRAGILE".equals(product.getType())) {
            return "FRAGILE_ZONE";
        }
        // Rule 2: Check if the product requires express handling.
        else if ("EXPRESS".equals(product.getType())) {
            return "PRIORITY_PROCESSING_ZONE";
        }
        // Rule 3: Check if the product is heavy (weight > 20.0).
        else if (product.getWeight() > 20.0) {
            return "HEAVY_GOODS_ZONE";
        }
        // Rule 4: Default case for all other products.
        else {
            return "STANDARD_ZONE";
        }
    }
}