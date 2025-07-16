ALTER TABLE voluntaries DROP COLUMN host_agency;
ALTER TABLE voluntaries ADD COLUMN agency_id INT REFERENCES agencies(id) NOT NULL;