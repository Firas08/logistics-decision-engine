package com.logistics.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

/**
 * JPA Entity representing a record of a storage location decision.
 * <p>
 * This class is mapped to a database table and stores all relevant information
 * about a product's assigned storage zone at a specific point in time.
 * <p>
 * Lombok annotations are used to automatically generate boilerplate code
 * such as getters, setters, constructors, etc., to keep the code clean.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DecisionRecord {

    /**
     * The unique identifier for the decision record.
     * It is generated automatically by the database.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The unique identifier of the product for which the decision was made.
     */
    private String productId;

    /**
     * The type of the product.
     */
    private String productType;

    /**
     * The weight of the product.
     */
    private double productWeight;

    /**
     * The volume of the product.
     */
    private double productVolume;

    /**
     * The storage zone assigned to the product based on the decision rules.
     */
    private String assignedZone;

    /**
     * The timestamp indicating when the decision was made.
     * This field is non-nullable in the database.
     */
    @Column(nullable = false)
    private LocalDateTime decisionTimestamp;

    /**
     * Custom constructor to create a DecisionRecord from product details.
     * The decision timestamp is automatically set to the current time upon creation.
     *
     * @param productId     The ID of the product.
     * @param productType   The type of the product.
     * @param productWeight The weight of the product.
     * @param productVolume The volume of the product.
     * @param assignedZone  The assigned storage zone.
     */
    public DecisionRecord(String productId, String productType, double productWeight, double productVolume, String assignedZone) {
        this.productId = productId;
        this.productType = productType;
        this.productWeight = productWeight;
        this.productVolume = productVolume;
        this.assignedZone = assignedZone;
        this.decisionTimestamp = LocalDateTime.now();
    }
}