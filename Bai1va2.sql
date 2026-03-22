CREATE DATABASE Hospital_DB;
USE Hospital_DB;

CREATE TABLE Pharmacy (
    medicine_name VARCHAR(100),
    stock INT
);

INSERT INTO Pharmacy VALUES ('Paracetamol', 100);
INSERT INTO Pharmacy VALUES ('Aspirin', 50);