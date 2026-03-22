CREATE DATABASE IF NOT EXISTS Hospital_Bai4;
USE Hospital_Bai4;

DROP TABLE IF EXISTS Patients;

CREATE TABLE Patients (
    full_name VARCHAR(100)
);

INSERT INTO Patients VALUES ('Nguyen Van A');
INSERT INTO Patients VALUES ('Tran Thi B');