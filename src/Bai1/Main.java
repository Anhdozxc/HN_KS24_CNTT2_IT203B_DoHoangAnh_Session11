package Bai1;
import java.sql.Connection;
public class Main {
    public static void main(String[] args) {
        Connection conn = null;
        try {
            conn = DBContext.getConnection();
            // neu tao ket noi lien tuc ma khong dong se gay ro ri tai nguyen
            // database co gioi han so connection nen se bi het ket noi
            // he thong co the bi treo communications link failure
            // dieu nay nguy hiem voi he thong y te can chay 24/7

            if (conn != null) {
                System.out.println("He thong hoat dong on dinh");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBContext.closeConnection(conn);
        }
    }
}