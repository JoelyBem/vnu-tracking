ALTER TABLE voluntaries ADD COLUMN host_agency varchar(100) NOT NULL;
ALTER TABLE voluntaries DROP COLUMN agency_id;