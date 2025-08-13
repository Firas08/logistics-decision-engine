package com.logistics.repository;

import com.logistics.model.DecisionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing {@link DecisionRecord} entities.
 * <p>
 * This interface extends Spring Data JPA's {@link JpaRepository},
 * providing standard CRUD (Create, Read, Update, Delete) operations
 * for {@code DecisionRecord} objects. Spring automatically generates
 * the implementation at runtime.
 * </p>
 */
@Repository
public interface DecisionRecordRepository extends JpaRepository<DecisionRecord, Long> {
    // By extending JpaRepository, this interface automatically inherits
    // common persistence methods such as save(), findById(), findAll(), delete(), etc.

}