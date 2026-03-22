package Bai2;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class Main {
    public static void main(String[] args) {
        Connection conn = null;
        try {
            conn = DBContext.getConnection();
            Statement stmt = conn.createStatement();
            // truy vấn danh sách thuốc
            ResultSet rs = stmt.executeQuery("SELECT medicine_name, stock FROM Pharmacy");
            // Phân thích:
            // dùng if(rs.next()) chỉ kiểm tra 1 dòng đầu tiên
            // nên chỉ in được 1 thuốc
            // cần dùng while để duyệt toàn bộ các dòng trong ResultSet
            // con trỏ của ResultSet:
            // ban đầu trỏ trước dòng đầu tiên
            // mỗi lần gọi next() sẽ nhảy xuống dòng tiếp theo

            System.out.println("Danh sách thuốc:");
            while (rs.next()) {
                // lấy dữ liệu từng dòng
                String name = rs.getString("medicine_name");
                int stock = rs.getInt("stock");

                System.out.println("Thuốc: " + name + " - Số lượng: " + stock);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBContext.closeConnection(conn);
        }
    }
}