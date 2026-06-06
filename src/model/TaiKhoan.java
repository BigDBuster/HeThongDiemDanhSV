/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Admin
 */

public class TaiKhoan {
    private String tenDangNhap;
    private String matKhau;
    private String chucVu;
    private String hoTen;

    // Hàm khởi tạo (Constructor)
    public TaiKhoan(String tenDangNhap, String matKhau, String chucVu, String hoTen) {
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.chucVu = chucVu;
        this.hoTen = hoTen;
    }

    // Các hàm Getter để lấy dữ liệu ra
    public String getTenDangNhap() { 
        return tenDangNhap; 
    }
    public String getMatKhau() {
        return matKhau;
    }
    public String getChucVu() {
        return chucVu; 
    }
    public String getHoTen() { 
        return hoTen; 
    }
}
