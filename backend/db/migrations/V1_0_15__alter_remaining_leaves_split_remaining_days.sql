ALTER TABLE remaining_leaves RENAME COLUMN remaining_days TO remaining_days_int_part;
ALTER TABLE remaining_leaves ALTER COLUMN remaining_days_int_part TYPE INTEGER;
ALTER TABLE remaining_leaves ADD COLUMN remaining_days_decimal_part INTEGER NOT NULL;