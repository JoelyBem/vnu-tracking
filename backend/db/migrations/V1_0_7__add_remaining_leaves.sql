CREATE TABLE remaining_leaves (
    id SERIAL NOT NULL PRIMARY KEY,
    voluntary_id INTEGER NOT NULL REFERENCES voluntaries ON DELETE CASCADE,
    type VARCHAR(50) NOT NULL,
    remaining_days FLOAT NOT NULL
);

ALTER TABLE remaining_leaves ADD CONSTRAINT uq_remaining_leave UNIQUE (voluntary_id, type);