package bai03;

import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
//        String sql = "UPDATE Beds SET bed_status = 'Occupied' WHERE bed_id = " + inputId;
//        stmt.executeUpdate(sql);
//        System.out.println("Đã cập nhật giường bệnh thành công");
        /*
        * Giá trị trả về của executeUpdate() có ý nghĩa là số dòng (row) bị ảnh hưởng. Nếu giá trị trả về
        * bằng 0, nghĩa là không có bản ghi nào được cập nhật, từ đó có thể xác định mã giường không
        * tồn tại và đưa ra thông báo phù hợp
        * */
        int inputId = 1; // thêm vào để khỏi báo lỗi
        Statement stmt = null;
        try{
            String sql = "UPDATE Beds SET bed_status = 'Occupied' WHERE bed_id = " + inputId;
            int rowsAffected = stmt.executeUpdate(sql);

            if (rowsAffected > 0) {
                System.out.println("Đã cập nhật giường bệnh thành công");
            } else {
                System.out.println("Lỗi: Mã giường không tồn tại!");
            }
        }catch(Exception e){}


    }
}
