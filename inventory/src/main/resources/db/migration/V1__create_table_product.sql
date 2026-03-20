CREATE TABLE IF NOT EXISTS product(
    id CHAR(36) PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    description VARCHAR(255),
    unit_measure VARCHAR(50) DEFAULT 'UNIT',
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at DATETIME NOT NULL,
    updated_at DATETIME
);