package Bai4;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Connection conn = null;
        Scanner sc = new Scanner(System.in);
        try {
            conn = DBContext.getConnection();
            Statement stmt = conn.createStatement();
            // nhập tên bệnh nhân
            System.out.print("Nhập tên bệnh nhân: ");
            String patientName = sc.nextLine();
            // PHÂN TÍCH:
            // nếu hacker nhập: ' OR '1'='1
            // câu SQL sẽ thành:
            // SELECT * FROM Patients WHERE full_name = '' OR '1'='1'
            // điều kiện '1'='1' luôn đúng
            // -> WHERE luôn TRUE -> trả về toàn bộ dữ liệu

            // XỬ LÝ:
            // loại bỏ ký tự nguy hiểm: ', --, ;
            patientName = patientName.replace("'", "");
            patientName = patientName.replace("--", "");
            patientName = patientName.replace(";", "");
            // câu lệnh SQL sau khi làm sạch
            String sql = "SELECT * FROM Patients WHERE full_name = '" + patientName + "'";
            ResultSet rs = stmt.executeQuery(sql);
            System.out.println("Kết quả tìm kiếm:");
            while (rs.next()) {
                System.out.println("Tên: " + rs.getString("full_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBContext.closeConnection(conn);
        }
    }
}