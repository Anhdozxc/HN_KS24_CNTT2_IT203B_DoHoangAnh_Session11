CREATE DATABASE IF NOT EXISTS Hospital_Bai5;
USE Hospital_Bai5;

DROP TABLE IF EXISTS Doctors;

CREATE TABLE Doctors (
    doctor_id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100),
    specialty VARCHAR(100)
);