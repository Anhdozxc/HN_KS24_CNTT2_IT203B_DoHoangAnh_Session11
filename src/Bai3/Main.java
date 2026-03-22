package Bai3;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Connection conn = null;
        Scanner sc = new Scanner(System.in);
        try {
            conn = DBContext.getConnection();
            Statement stmt = conn.createStatement();
            // nhập mã giường từ bàn phím
            System.out.print("Nhập mã giường: ");
            String inputId = sc.nextLine();
            // câu lệnh cập nhật trạng thái giường
            String sql = "UPDATE Beds SET bed_status = 'Dang su dung' WHERE bed_id = '" + inputId + "'";
            // executeUpdate trả về số dòng bị ảnh hưởng
            int rows = stmt.executeUpdate(sql);
            // Phân thích:
            // nếu rows = 0 -> không có dòng nào bị cập nhật -> mã giường không tồn tại
            // nếu rows > 0 -> cập nhật thành công
            if (rows > 0) {
                System.out.println("Cập nhật giường bệnh thành công!");
            } else {
                System.out.println("Lỗi: Mã giường không tồn tại!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBContext.closeConnection(conn);
        }
    }
}