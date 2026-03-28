CREATE TABLE IF NOT EXISTS stock (
    id CHAR(36) PRIMARY KEY,
    product_id CHAR(36) NOT NULL,
    location_id CHAR(36) NOT NULL,
    current_stock INT NOT NULL DEFAULT 0,
    minimum_stock INT NOT NULL DEFAULT 0,
    maximum_stock INT NOT NULL DEFAULT 0,
    reorder_point INT NOT NULL DEFAULT 0,
    last_movement_at DATETIME,
    created_at DATETIME NOT NULL,
    updated_at DATETIME,

    CONSTRAINT fk_stock_product
        FOREIGN KEY (product_id) REFERENCES product(id)
);