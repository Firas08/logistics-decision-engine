package com.logistics.service;

import com.logistics.model.DecisionRecord;
import com.logistics.model.Product;
import com.logistics.repository.DecisionRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate; // Consider using WebClient for production environments

/**
 * Service responsible for orchestrating the decision-making and recording process
 * for product storage locations. It integrates with the Code Generator microservice
 * and the storage rule engine, while persisting decision records.
 */
@Service
public class DecisionService {

    private final StorageRuleEngine storageRuleEngine;
    private final DecisionRecordRepository decisionRecordRepository;

    // URL of the logistics-code-generator microservice.
    // Assuming it runs on port 8081 and has an endpoint to generate a code based on product type.
    private static final String CODE_GENERATOR_URL = "http://localhost:8081/api/codes/generate?type=";

    /**
     * Constructs a new DecisionService with the required dependencies.
     * Spring's @Autowired annotation handles dependency injection.
     *
     * @param storageRuleEngine      The engine responsible for determining storage locations.
     * @param decisionRecordRepository The repository for persisting decision records.
     */
    @Autowired
    public DecisionService(StorageRuleEngine storageRuleEngine, DecisionRecordRepository decisionRecordRepository) {
        this.storageRuleEngine = storageRuleEngine;
        this.decisionRecordRepository = decisionRecordRepository;
    }

    /**
     * Decides the optimal storage location for a given product and records this decision.
     * <p>
     * This method performs the following steps:
     * 1. Checks if the product already has an ID. If not, it calls the external
     * code-generator microservice to obtain a unique product ID.
     * 2. Delegates the storage location decision to the {@link StorageRuleEngine}.
     * 3. Creates and saves a {@link DecisionRecord} of the assignment to the database.
     * </p>
     *
     * @param product The product for which to decide and record the storage location.
     * @return The assigned storage zone as a String.
     * @throws RuntimeException if there's an issue communicating with the Code Generator service
     * or if the product ID cannot be generated.
     */
    @Transactional // Ensures atomicity: all operations within this method succeed or all are rolled back.
    public String decideAndRecordStorageLocation(Product product) {
        // --- Step 1: Generate Product ID if missing ---
        // Before making a decision, ensure the product has a unique identifier.
        if (product.getId() == null || product.getId().isEmpty()) {
            System.out.println("Product ID is missing, attempting to call Code Generator..."); // Log for debugging.
            try {
                // Instantiating RestTemplate directly is generally not recommended for production.
                // It's better to configure it as a Spring bean or use Spring's WebClient for reactive programming.
                RestTemplate restTemplate = new RestTemplate();

                // Construct the full URL for the code generator, appending the product's type.
                // The product type (e.g., "HEAVY", "EXPRESS") determines the code format generated.
                String generatorUrl = CODE_GENERATOR_URL + product.getType().toUpperCase();

                System.out.println("Calling Code Generator at: " + generatorUrl); // Log the external service call.

                // Make a GET request to the code-generator microservice to obtain a new ID.
                ResponseEntity<String> response = restTemplate.getForEntity(
                        generatorUrl,
                        String.class
                );

                // Check if the response was successful (HTTP 2xx status) and contains a body.
                if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                    product.setId(response.getBody()); // Set the newly generated ID to the product.
                    System.out.println("Successfully generated Product ID: " + product.getId());
                } else {
                    // Handle cases where the ID generation failed or returned an unexpected response.
                    String errorMessage = "Failed to get ID from Code Generator. Status: " + response.getStatusCode() + ", Body: " + response.getBody();
                    System.err.println(errorMessage); // Log the error to standard error stream.
                    throw new RuntimeException(errorMessage); // Propagate as a runtime exception.
                }
            } catch (Exception e) {
                // Catch any exceptions that occur during the API call (e.g., connection issues, network errors).
                System.err.println("Error communicating with Code Generator: " + e.getMessage());
                throw new RuntimeException("Error communicating with code generation service.", e);
            }
        } else {
            // If the product already has an ID, skip the code generation step to avoid unnecessary calls.
            System.out.println("Product already has ID: " + product.getId() + ". Skipping Code Generation.");
        }

        // --- Step 2: Decision Logic ---
        // Delegate the core decision-making process to the StorageRuleEngine.
        // This engine applies business rules to determine the best storage location based on product attributes.
        String assignedZone = storageRuleEngine.decideStorageLocation(product);
        System.out.println("Decision made for product " + product.getId() + ": " + assignedZone);

        // --- Step 3: Record the Decision ---
        // Create a new DecisionRecord object to store the details of the decision made.
        DecisionRecord record = new DecisionRecord(
                product.getId(),
                product.getType(),
                product.getWeight(),
                product.getVolume(),
                assignedZone
        );
        // Save the decision record to the database via the repository.
        // This ensures that all storage decisions are logged for auditing and analysis.
        decisionRecordRepository.save(record);
        System.out.println("Decision recorded in DB for product: " + product.getId());

        // Return the final assigned storage zone.
        return assignedZone;
    }
}