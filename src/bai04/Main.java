package bai04;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) throws SQLException {
//        String patientName = " ' OR '1'='1"; //giả lập chuỗi tấn công từ hacker
//        String sql = "SELECT * FROM Patients WHERE full_name = '" + patientName + "'";
//        ResultSet rs = stmt.executeQuery(sql);
//        //Kết quả: Trả về toàn bộ bệnh nhân trong DB thay vì một người
        /*
        * Phân tích luồng thực thi của câu lệnh SQL sau khi bị nối chuỗi:
        * -Câu SQL được nối chuỗi sẽ là:
        * -SELECT * FROM Patients WHERE full_name = '' OR '1'='1'
        * Mệnh đề WHERE luôn đúng (true) trong trường hợp này vì:
        * (1)full_name = '' → không đúng với bất kỳ tên nào
        * (2)'1'='1' → luôn đúng
        * (3)OR nối hai điều kiện
        * Từ (1)(2)(3) => toàn bộ mệnh đề trở thành true
        * */
        //Giải pháp xử lý:
        Statement stmt = null;
        String patientName = "' OR '1'='1"; // giả lập tấn công

        // Loại bỏ các ký tự nguy hiểm sử dụng
        patientName = patientName.replaceAll("[--;']", "");

        // Sau khi xử lý
        String sql = "SELECT * FROM Patients WHERE full_name = '" + patientName + "'";

        ResultSet rs = stmt.executeQuery(sql);
    }
}
