package bai02;

import bai01.DBContext;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        /*
        * Lệnh if chỉ kiểm tra được một lần nên chỉ xử Để duyệt toàn bộ danh sách, cần sử dụng vòng lặp while
        * vì con trỏ của ResultSet sẽ di chuyển từng dòng mỗi lần gọi next() cho đến khi hết dữ liệu.
        */
        Connection con = null;
        Statement stmt = null;

        try {
            con = DBContext.getHopitalConn();
            stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT medicine_name, stock FROM pharmacy");

            while (rs.next()) {
                System.out.println("Thuốc: " + rs.getString("medicine_name"));
            }

        } catch (Exception e) {
        }
    }
}
