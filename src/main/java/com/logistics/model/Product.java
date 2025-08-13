package com.logistics.model;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * JPA Entity representing a product in the logistics system.
 * This class is mapped to the 'products' table in the database and stores
 * core information about each product, such as its type, weight, and volume.
 */
@Entity
@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    /**
     * The unique identifier for the product.
     * This field serves as the primary key of the 'products' table.
     */
    @Id
    @Column(name = "product_id", unique = true, nullable = false)
    private String id;

    /**
     * The type of the product.
     * This field is used to categorize products.
     */
    @Column(name = "product_type", nullable = false)
    private String type;

    /**
     * The weight of the product.
     */
    @Column(name = "product_weight")
    private double weight;

    /**
     * The volume of the product.
     */
    @Column(name = "product_volume")
    private double volume;

    /**
     * Retrieves the type of the product.
     * @return The product type.
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type of the product.
     * @param type The product type to set.
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Retrieves the unique ID of the product.
     * @return The product ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the unique ID of the product.
     * @param id The product ID to set.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the weight of the product.
     * @return The product weight.
     */
    public double getWeight() {
        return weight;
    }

    /**
     * Sets the weight of the product.
     * @param weight The product weight to set.
     */
    public void setWeight(double weight) {
        this.weight = weight;
    }

    /**
     * Retrieves the volume of the product.
     * @return The product volume.
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Sets the volume of the product.
     * @param volume The product volume to set.
     */
    public void setVolume(double volume) {
        this.volume = volume;
    }
}