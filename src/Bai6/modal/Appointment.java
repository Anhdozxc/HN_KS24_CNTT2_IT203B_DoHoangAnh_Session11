package Bai6.model;

// lớp lưu thông tin lịch khám
public class Appointment {
    public int id;
    public String patient_name;
    public String appointment_date;
    public String doctor_name;
    public String status;

    public Appointment(int id, String patient_name, String appointment_date, String doctor_name, String status) {
        this.id = id;
        this.patient_name = patient_name;
        this.appointment_date = appointment_date;
        this.doctor_name = doctor_name;
        this.status = status;
    }

    public Appointment(String patient_name, String appointment_date, String doctor_name, String status) {
        this.patient_name = patient_name;
        this.appointment_date = appointment_date;
        this.doctor_name = doctor_name;
        this.status = status;
    }
}