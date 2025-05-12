ALTER TABLE users RENAME TO administrators;
ALTER TABLE administrators DROP COLUMN regional_unit;
ALTER TABLE administrators DROP COLUMN eod_date;
ALTER TABLE administrators DROP COLUMN duty_station;
ALTER TABLE administrators DROP COLUMN eod_at_duty_station;
ALTER TABLE administrators DROP COLUMN host_agency;
ALTER TABLE administrators DROP COLUMN place_of_home_leave;
ALTER TABLE administrators DROP COLUMN manager_id;
