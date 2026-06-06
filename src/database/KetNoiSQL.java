package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class KetNoiSQL {

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // SỬA LẠI DÒNG URL THÀNH 1 DÒNG CHUẨN NÀY ĐỂ TRÁNH LỖI NỐI CHUỖI
            String url = "jdbc:sqlserver://localhost:1433;databaseName=HeThongDiemDanhSV;encrypt=true;trustServerCertificate=true;";

            String user = "sa";
            String password = "123";

            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Kết nối SQL thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}