CREATE DATABASE IF NOT EXISTS Hospital_Bai3;
USE Hospital_Bai3;

DROP TABLE IF EXISTS Beds;

CREATE TABLE Beds (
    bed_id VARCHAR(20),
    bed_status VARCHAR(50)
);

INSERT INTO Beds VALUES ('Bed_1', 'Trong');
INSERT INTO Beds VALUES ('Bed_2', 'Trong');