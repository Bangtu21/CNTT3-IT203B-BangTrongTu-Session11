package bai01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBContext {
    /* Việc liên tục tạo Connection mà không đóng (close) hoặc không quản lý tập trung là cực kỳ nguy hiểm
    vì có thể gây rò rỉ kết nối khiến cho Quá tải tài nguyên hệ thống khiến cho
    gây ra lỗi "Communications link failure"
    */
    /*
    * Viết lại lớp DBContext sử dụng hằng số cho cấu hình và đảm bảo mọi phương thức truy vấn đều phải
    * đóng kết nối trong khối finally
    * */
    private final static String DRIVER = "com.mysql.cj.jdbc.Driver";
    private final static String URL = "jdbc:mysql://localhost:3306/Hopital_DB?createDatabaseIfNotExist=true";
    private final static String USERNAME = "root";
    private final static String PASSWORD = "21012005";

    public static Connection getHopitalConn() {
        Connection con = null;
        try {
            Class.forName(DRIVER);

            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return con;
    }

}
