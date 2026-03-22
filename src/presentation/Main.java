package presentation;

import utils.DatabaseConnection;

import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        System.out.println("Chuẩn bị kết nối");

        //Mở kết nối
        Connection con = DatabaseConnection.openConnection();

        //Câu lệnh sql
        String sql = "SELECT * FROM persons";

        System.out.println("Kết nối thành công");
    }
}