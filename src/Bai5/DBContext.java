package Bai5;
import java.sql.Connection;
import java.sql.DriverManager;
public class DBContext {
    private static final String URL = "jdbc:mysql://localhost:3306/Hospital_Bai5";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}