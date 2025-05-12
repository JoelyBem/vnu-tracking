CREATE TABLE managers (
                       id SERIAL NOT NULL PRIMARY KEY,
                       username VARCHAR(45) UNIQUE NOT NULL,
                       password VARCHAR(45) NOT NULL,
                       enabled BOOLEAN NOT NULL,
                       first_name varchar(100) NOT NULL,
                       last_name varchar(100) NOT NULL,
                       identification_number INT UNIQUE NOT NULL,
                       authority varchar(100) NOT NULL,
                       host_agency varchar(100) NOT NULL
);