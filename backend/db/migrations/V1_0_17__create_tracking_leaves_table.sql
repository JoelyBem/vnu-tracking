CREATE TABLE requested_leaves (
    id SERIAL NOT NULL,
    voluntary_id INTEGER NOT NULL REFERENCES voluntaries,
    type VARCHAR(100) NOT NULL,
    requested_days_int_part INTEGER NOT NULL,
    requested_days_decimal_part INTEGER NOT NULL,
    from_date DATE NOT NULL,
    to_date DATE NOT NULL,
    status VARCHAR(100) NOT NULL,
    requested_on TIMESTAMP NOT NULL
)