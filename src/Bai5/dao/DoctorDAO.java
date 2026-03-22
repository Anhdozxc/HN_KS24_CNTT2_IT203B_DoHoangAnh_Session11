package Bai5.dao;
import Bai5.DBContext;
import Bai5.model.Doctor;
import java.sql.*;
import java.util.ArrayList;
public class DoctorDAO {
    // lấy danh sách bác sĩ
    public static ArrayList<Doctor> getAll() {
        ArrayList<Doctor> list = new ArrayList<>();
        try {
            Connection conn = DBContext.getConnection();
            String sql = "SELECT * FROM Doctors";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Doctor d = new Doctor(
                        rs.getString("doctor_id"),
                        rs.getString("name"),
                        rs.getString("specialty")
                );
                list.add(d);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    // thêm bác sĩ (dùng PreparedStatement tránh lỗi nhập liệu)
    public static void insert(Doctor d) {
        try {
            Connection conn = DBContext.getConnection();

            String sql = "INSERT INTO Doctors VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, d.id);
            ps.setString(2, d.name);
            ps.setString(3, d.specialty);

            ps.executeUpdate();

            System.out.println("Thêm bác sĩ thành công!");

            conn.close();

        } catch (Exception e) {
            // bắt lỗi trùng khóa chính
            System.out.println("Lỗi: Mã bác sĩ đã tồn tại hoặc dữ liệu không hợp lệ!");
        }
    }
    // thống kê chuyên khoa
    public static void countBySpecialty() {
        try {
            Connection conn = DBContext.getConnection();

            String sql = "SELECT specialty, COUNT(*) AS total FROM Doctors GROUP BY specialty";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getString("specialty") + " - " + rs.getInt("total")
                );
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}