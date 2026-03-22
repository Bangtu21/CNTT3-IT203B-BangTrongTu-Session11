package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private final static String DRIVER = "com.mysql.cj.jdbc.Driver";
    private final static String URL = "jdbc:mysql://localhost:3306/session11?createDatabaseIfNotExist=true";
    private final static String USERNAME = "root";
    private final static String PASSWORD = "21012005";

    //Mở kết nối
    public static Connection openConnection() {
        Connection con = null;
        try {
            Class.forName(DRIVER); // khai báo cho java biết driver

            // mở kết nối
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);


        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return con;
    }


    //Hàm đóng kết nối
}
