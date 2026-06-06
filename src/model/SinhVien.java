/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Admin
 */
public class SinhVien {
    private String mssv;
    private String hoTen;
    private String ngaySinh;
    private String gioiTinh;
    private String lop;
    private String soDienThoai;
    private String chuyenNganh;

    // Constructor (Hàm khởi tạo)
    public SinhVien(String mssv, String hoTen, String lop, String gioiTinh, String ngaySinh, String chuyenNganh, String soDienThoai) {
        this.mssv = mssv;
        this.hoTen = hoTen;
        this.lop = lop;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.chuyenNganh = chuyenNganh;
        this.soDienThoai = soDienThoai;
    }

    // Các hàm Getter và Setter để lấy/sửa dữ liệu
    public String getMssv() { return mssv; }
    public String getHoTen() { return hoTen; }
    public String getLop() { return lop; }
    public String getGioiTinh() { return gioiTinh; }
    public String getNgaySinh() { return ngaySinh; }
    public String getChuyenNganh() { return chuyenNganh; }
    public String getSoDienThoai() { return soDienThoai; }
}
