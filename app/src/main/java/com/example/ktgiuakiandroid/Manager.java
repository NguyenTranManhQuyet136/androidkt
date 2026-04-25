package com.example.ktgiuakiandroid;

/**
 * Lớp Manager kế thừa từ Employee
 */
public class Manager extends Employee {
    private double phuCapChucVu;

    public Manager() {
    }

    public Manager(String maNV, String hoTen, double luongCoBan, double phuCapChucVu) {
        super(maNV, hoTen, luongCoBan);
        setPhuCapChucVu(phuCapChucVu);
    }

    public double getPhuCapChucVu() {
        return phuCapChucVu;
    }

    public void setPhuCapChucVu(double phuCapChucVu) {
        if (phuCapChucVu >= 0) {
            this.phuCapChucVu = phuCapChucVu;
        } else {
            this.phuCapChucVu = 0;
        }
    }

    @Override
    public double tinhLuong() {
        return getLuongCoBan() + phuCapChucVu;
    }

    @Override
    public String getLoaiNV() {
        return "Manager";
    }
}
