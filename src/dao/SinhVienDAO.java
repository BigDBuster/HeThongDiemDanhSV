package dao;

import database.KetNoiSQL; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.SinhVien; 

public class SinhVienDAO {

    // 1. HÀM LẤY DANH SÁCH (Đã sửa thành getConnection)
    public List<SinhVien> getAll() {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien";
        try {
            Connection conn = KetNoiSQL.getConnection(); // 🟢 ĐÃ SỬA CHỖ NÀY
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                SinhVien sv = new SinhVien(
                    rs.getString("MSSV"),
                    rs.getString("HoTen"),
                    rs.getString("Lop"),
                    rs.getString("GioiTinh"),
                    rs.getString("NgaySinh"),
                    rs.getString("ChuyenNganh"),
                    rs.getString("SoDienThoai")
                );
                list.add(sv);
            }
            rs.close(); st.close(); conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 2. HÀM THÊM MỚI (Đã sửa thành getConnection)
    public boolean add(SinhVien sv) {
        String sql = "INSERT INTO SinhVien(MSSV, HoTen, Lop, GioiTinh, NgaySinh, ChuyenNganh, SoDienThoai) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = KetNoiSQL.getConnection(); // 🟢 ĐÃ SỬA CHỖ NÀY
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, sv.getMssv());
            ps.setString(2, sv.getHoTen());
            ps.setString(3, sv.getLop());
            ps.setString(4, sv.getGioiTinh());
            ps.setString(5, sv.getNgaySinh());
            ps.setString(6, sv.getChuyenNganh());
            ps.setString(7, sv.getSoDienThoai());
            
            int row = ps.executeUpdate();
            ps.close(); conn.close();
            return row > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 3. HÀM CẬP NHẬT (Đã sửa thành getConnection)
    public boolean update(SinhVien sv) {
        String sql = "UPDATE SinhVien SET HoTen=?, Lop=?, GioiTinh=?, NgaySinh=?, ChuyenNganh=?, SoDienThoai=? WHERE MSSV=?";
        try {
            Connection conn = KetNoiSQL.getConnection(); // 🟢 ĐÃ SỬA CHỖ NÀY
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, sv.getHoTen());
            ps.setString(2, sv.getLop());
            ps.setString(3, sv.getGioiTinh());
            ps.setString(4, sv.getNgaySinh());
            ps.setString(5, sv.getChuyenNganh());
            ps.setString(6, sv.getSoDienThoai());
            ps.setString(7, sv.getMssv());
            
            int row = ps.executeUpdate();
            ps.close(); conn.close();
            return row > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. HÀM XÓA (Đã sửa thành getConnection)
    public boolean delete(String mssv) {
        String sql = "DELETE FROM SinhVien WHERE MSSV=?";
        try {
            Connection conn = KetNoiSQL.getConnection(); // 🟢 ĐÃ SỬA CHỖ NÀY
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, mssv);
            
            int row = ps.executeUpdate();
            ps.close(); conn.close();
            return row > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}