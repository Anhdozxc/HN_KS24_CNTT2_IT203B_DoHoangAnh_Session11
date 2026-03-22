package Bai6.repository;
import Bai6.DatabaseConnection;
import Bai6.model.Appointment;
import java.sql.*;
import java.util.ArrayList;
public class AppointmentRepository {
    // thêm lịch khám
    public static void addAppointment(Appointment a) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO appointments(patient_name, appointment_date, doctor_name, status) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, a.patient_name);
            ps.setString(2, a.appointment_date);
            ps.setString(3, a.doctor_name);
            ps.setString(4, a.status);

            ps.executeUpdate();
            System.out.println("Thêm lịch khám thành công!");

            conn.close();
        } catch (Exception e) {
            System.out.println("Lỗi khi thêm!");
        }
    }
    // cập nhật
    public static void updateAppointment(Appointment a) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "UPDATE appointments SET patient_name=?, appointment_date=?, doctor_name=?, status=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, a.patient_name);
            ps.setString(2, a.appointment_date);
            ps.setString(3, a.doctor_name);
            ps.setString(4, a.status);
            ps.setInt(5, a.id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Cập nhật thành công!");
            } else {
                System.out.println("Không tìm thấy ID!");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // xóa
    public static void deleteAppointment(int id) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "DELETE FROM appointments WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Xóa thành công!");
            } else {
                System.out.println("Không tìm thấy ID!");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // lấy theo id
    public static void getAppointmentById(int id) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM appointments WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(rs.getInt("id") + " - " +
                        rs.getString("patient_name") + " - " +
                        rs.getString("appointment_date") + " - " +
                        rs.getString("doctor_name") + " - " +
                        rs.getString("status"));
            } else {
                System.out.println("Không tìm thấy!");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // lấy tất cả
    public static void getAllAppointments() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM appointments";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " +
                        rs.getString("patient_name") + " - " +
                        rs.getString("appointment_date") + " - " +
                        rs.getString("doctor_name") + " - " +
                        rs.getString("status"));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}