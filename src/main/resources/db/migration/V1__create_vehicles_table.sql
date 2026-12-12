CREATE TABLE vehicles (
    id UUID PRIMARY KEY,
    brand VARCHAR(50) NOT NULL,
    model VARCHAR(100) NOT NULL,
    color VARCHAR(30) NOT NULL,
    manufacture_year INTEGER NOT NULL,
    model_year INTEGER NOT NULL,
    plate VARCHAR(10) UNIQUE,
    auction_price NUMERIC(12, 2) NOT NULL,
    auction_fee NUMERIC(12, 2) NOT NULL DEFAULT 0.00,
    target_sale_price NUMERIC(12, 2),
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);