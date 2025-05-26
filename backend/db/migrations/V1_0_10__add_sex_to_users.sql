ALTER TABLE voluntaries ADD COLUMN sex varchar(2);
UPDATE voluntaries SET sex = 'M';
ALTER TABLE voluntaries ALTER COLUMN sex SET NOT NULL;

ALTER TABLE administrators ADD COLUMN sex varchar(2);
UPDATE administrators SET sex = 'M';
ALTER TABLE administrators ALTER COLUMN sex SET NOT NULL;

ALTER TABLE managers ADD COLUMN sex varchar(2);
UPDATE managers SET sex = 'M';
ALTER TABLE managers ALTER COLUMN sex SET NOT NULL;