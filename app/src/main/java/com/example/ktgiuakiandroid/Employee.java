package com.example.ktgiuakiandroid;

import java.io.Serializable;
import java.util.Objects;

/**
 * Lớp trừu tượng Employee - Đại diện cho một nhân viên cơ bản
 */
public abstract class Employee implements Serializable {
    private String maNV;
    private String hoTen;
    private double luongCoBan;

    public Employee() {
    }

    public Employee(String maNV, String hoTen, double luongCoBan) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        setLuongCoBan(luongCoBan); // Sử dụng setter để kiểm tra dữ liệu
    }

    // Getter và Setter với kiểm tra tính đóng gói
    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
        } else {
            this.luongCoBan = 0;
        }
    }

    // Phương thức trừu tượng tính lương - Tính đa hình
    public abstract double tinhLuong();

    // Phương thức hiển thị thông tin
    public abstract String getLoaiNV();

    public String hienThiThongTin() {
        return "Mã: " + maNV + " - Tên: " + hoTen + " - Lương: " + String.format("%.0f", tinhLuong());
    }

    // Thêm equals và hashCode để so sánh nhân viên dựa trên mã nhân viên
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(maNV, employee.maNV);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maNV);
    }
}
