package dao;

import database.KetNoiSQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.DiemDanh;

public class DiemDanhDAO {

    // Thêm điểm danh
    public boolean themDiemDanh(DiemDanh dd) {

        try {

            Connection conn = KetNoiSQL.getConnection();

            String sql = "INSERT INTO DiemDanh VALUES (?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, dd.getMssv());
            ps.setString(2, dd.getNgay());
            ps.setString(3, dd.getTrangThai());

            int result = ps.executeUpdate();

            conn.close();

            return result > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Lấy lịch sử điểm danh theo MSSV
    public ArrayList<DiemDanh> getDanhSachTheoMSSV(String mssv) {

        ArrayList<DiemDanh> list = new ArrayList<>();

        try {

            Connection conn = KetNoiSQL.getConnection();

            String sql = "SELECT * FROM DiemDanh WHERE MSSV = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, mssv);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                DiemDanh dd = new DiemDanh(

                        rs.getInt("ID"),
                        rs.getString("MSSV"),
                        rs.getString("Ngay"),
                        rs.getString("TrangThai")
                );

                list.add(dd);
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}