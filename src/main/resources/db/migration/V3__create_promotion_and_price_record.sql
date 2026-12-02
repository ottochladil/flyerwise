CREATE TABLE promotion (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    product_id BIGINT NOT NULL REFERENCES product (id),
    store_id BIGINT NOT NULL REFERENCES store (id),
    price NUMERIC(10,2) NOT NULL,
    regular_price NUMERIC(10,2),
    valid_from DATE NOT NULL,
    valid_to DATE NOT NULL,
    loyalty_card_only BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMPTZ NOT NULL  DEFAULT now(),
    CONSTRAINT chk_promotion_price check (price > 0),
    CONSTRAINT chk_promotion_regular_price CHECK (regular_price IS NULL OR regular_price > price),
    CONSTRAINT chk_promotion_valid_range CHECK (valid_to >= valid_from)
);

CREATE INDEX idx_promotion_store_valid ON promotion (store_id, valid_from, valid_to);

CREATE TABLE price_record (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    product_id BIGINT NOT NULL REFERENCES product (id),
    store_id BIGINT NOT NULL REFERENCES store (id),
    promotion_id BIGINT REFERENCES promotion (id),
    price NUMERIC(10,2) NOT NULL,
    unit_price NUMERIC(10,2) NOT NULL,
    observed_on DATE NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT chk_price_record_price CHECK (price > 0),
    CONSTRAINT chk_price_record_unit_price CHECK (unit_price > 0)
);

CREATE INDEX idx_price_record_product_observed ON price_record (product_id, observed_on);