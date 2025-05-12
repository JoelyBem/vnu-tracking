CREATE TABLE voluntaries (
                       id SERIAL NOT NULL PRIMARY KEY,
                       username VARCHAR(45) UNIQUE NOT NULL,
                       password VARCHAR(45) NOT NULL,
                       enabled BOOLEAN NOT NULL,
                       first_name varchar(100) NOT NULL,
                       last_name varchar(100) NOT NULL,
                       identification_number INT UNIQUE NOT NULL,
                       authority varchar(100) NOT NULL,
                       regional_unit VARCHAR(100) NOT NULL,
                       eod_date DATE NOT NULL,
                       duty_station VARCHAR(100) NOT NULL,
                       eod_at_duty_station DATE NOT NULL,
                       host_agency VARCHAR(100) NOT NULL,
                       place_of_home_leave VARCHAR(100) NOT NULL,
                       manager_id INTEGER NOT NULL REFERENCES managers
);