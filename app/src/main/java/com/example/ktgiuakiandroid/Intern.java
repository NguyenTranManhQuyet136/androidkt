package com.example.ktgiuakiandroid;

/**
 * Lớp Intern kế thừa từ Employee
 */
public class Intern extends Employee {
    private int soGioLam;

    public Intern() {
    }

    public Intern(String maNV, String hoTen, double luongCoBan, int soGioLam) {
        super(maNV, hoTen, luongCoBan);
        setSoGioLam(soGioLam);
    }

    public int getSoGioLam() {
        return soGioLam;
    }

    public void setSoGioLam(int soGioLam) {
        if (soGioLam >= 0) {
            this.soGioLam = soGioLam;
        } else {
            this.soGioLam = 0;
        }
    }

    @Override
    public double tinhLuong() {
        // Intern: lương = số giờ làm × 30000
        return soGioLam * 30000;
    }

    @Override
    public String getLoaiNV() {
        return "Intern";
    }
}
