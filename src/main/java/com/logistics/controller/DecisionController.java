package com.logistics.controller;

import com.logistics.model.Product;
import com.logistics.service.DecisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for handling decisions related to product storage.
 * This controller provides an API endpoint to receive product information
 * and determine the optimal storage location.
 */
@RestController
@RequestMapping("/api/v1/decisions")
public class DecisionController {

    private final DecisionService decisionService;

    @Autowired
    public DecisionController(DecisionService decisionService) {
        this.decisionService = decisionService;
    }

    /**
     * Endpoint to decide the storage location for a product.
     * This method receives a product via a POST request and delegates the
     * storage location decision to the DecisionService.
     *
     * @param product The product for which a storage location needs to be decided.
     * @return A ResponseEntity containing the decided storage location as a String.
     */
    @PostMapping("/storage-location")
    public ResponseEntity<String> decideStorageLocation(@RequestBody Product product) {
        System.out.println("Endpoint storage-location called with product: " + product);

        try {
            // Call the service method to handle the decision and record the result.
            String location = decisionService.decideAndRecordStorageLocation(product);

            System.out.println("Decision made and recorded for product " + product.getId() + ": " + location);

            return new ResponseEntity<>(location, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}