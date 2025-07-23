
ALTER TABLE managers ADD COLUMN IF NOT EXISTS agency_id INTEGER;

UPDATE managers SET agency_id = 1 WHERE agency_id IS NULL;

ALTER TABLE managers ALTER COLUMN agency_id SET NOT NULL;

ALTER TABLE managers
ADD CONSTRAINT fk_agency
FOREIGN KEY (agency_id) REFERENCES agencies(id);

ALTER TABLE managers DROP COLUMN IF EXISTS host_agency;
