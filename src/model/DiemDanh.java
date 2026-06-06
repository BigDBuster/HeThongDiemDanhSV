package model;

public class DiemDanh {

    private int id;
    private String mssv;
    private String ngay;
    private String trangThai;

    public DiemDanh() {
    }

    public DiemDanh(int id, String mssv, String ngay, String trangThai) {
        this.id = id;
        this.mssv = mssv;
        this.ngay = ngay;
        this.trangThai = trangThai;
    }

    public DiemDanh(String mssv, String ngay, String trangThai) {
        this.mssv = mssv;
        this.ngay = ngay;
        this.trangThai = trangThai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMssv() {
        return mssv;
    }

    public void setMssv(String mssv) {
        this.mssv = mssv;
    }

    public String getNgay() {
        return ngay;
    }

    public void setNgay(String ngay) {
        this.ngay = ngay;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
}