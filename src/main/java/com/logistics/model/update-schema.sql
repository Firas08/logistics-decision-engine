
CREATE TABLE decision_record
(
    id                 BIGINT AUTO_INCREMENT NOT NULL,
    product_id         VARCHAR(255)          NULL,
    product_type       VARCHAR(255)          NULL,
    product_weight     DOUBLE                NOT NULL,
    product_volume     DOUBLE                NOT NULL,
    assigned_zone      VARCHAR(255)          NULL,
    decision_timestamp datetime              NOT NULL,
    CONSTRAINT pk_decisionrecord PRIMARY KEY (id)
);