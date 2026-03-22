CREATE DATABASE IF NOT EXISTS MedicalAppointmentDB;
USE MedicalAppointmentDB;

DROP TABLE IF EXISTS appointments;

CREATE TABLE appointments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    patient_name VARCHAR(255),
    appointment_date DATE,
    doctor_name VARCHAR(255),
    status VARCHAR(50)
);