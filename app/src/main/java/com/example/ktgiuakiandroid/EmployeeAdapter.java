package com.example.ktgiuakiandroid;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;
import java.util.Locale;

/**
 * Adapter để hiển thị danh sách nhân viên lên ListView
 */
public class EmployeeAdapter extends ArrayAdapter<Employee> {
    private Context context;
    private int resource;
    private List<Employee> objects;

    public EmployeeAdapter(@NonNull Context context, int resource, @NonNull List<Employee> objects) {
        super(context, resource, objects);
        this.context = context;
        this.resource = resource;
        this.objects = objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(resource, parent, false);
        }

        Employee emp = objects.get(position);

        TextView tvMaTen = convertView.findViewById(R.id.tvMaTen);
        TextView tvLoaiNV = convertView.findViewById(R.id.tvLoaiNV);
        TextView tvLuong = convertView.findViewById(R.id.tvLuong);

        // Hiển thị thông tin (Câu 2.2)
        tvMaTen.setText(emp.getMaNV() + " - " + emp.getHoTen());
        tvLoaiNV.setText("Loại: " + emp.getLoaiNV());
        tvLuong.setText("Lương: " + String.format(Locale.getDefault(), "%,.0f VNĐ", emp.tinhLuong()));

        return convertView;
    }
}
