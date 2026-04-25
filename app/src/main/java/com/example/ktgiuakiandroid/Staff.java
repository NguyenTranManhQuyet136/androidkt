package com.example.ktgiuakiandroid;

/**
 * Lớp Staff kế thừa từ Employee
 */
public class Staff extends Employee {
    private int soNgayCong;

    public Staff() {
    }

    public Staff(String maNV, String hoTen, double luongCoBan, int soNgayCong) {
        super(maNV, hoTen, luongCoBan);
        setSoNgayCong(soNgayCong);
    }

    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int soNgayCong) {
        // Kiểm tra số ngày công từ 0 đến 26
        if (soNgayCong >= 0 && soNgayCong <= 26) {
            this.soNgayCong = soNgayCong;
        } else if (soNgayCong < 0) {
            this.soNgayCong = 0;
        } else {
            this.soNgayCong = 26;
        }
    }

    @Override
    public double tinhLuong() {
        return getLuongCoBan() * soNgayCong / 26;
    }

    @Override
    public String getLoaiNV() {
        return "Staff";
    }
}
