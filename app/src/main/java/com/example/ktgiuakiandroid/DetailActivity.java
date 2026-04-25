package com.example.ktgiuakiandroid;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class DetailActivity extends AppCompatActivity {

    private TextView tvDetailMa, tvDetailTen, tvDetailLoai, tvDetailLuongCB, tvDetailKhac, tvDetailTongLuong;
    private Button btnEdit, btnDelete, btnBack;
    private Employee employee;
    private int index;

    private static final int REQUEST_CODE_EDIT = 104;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        initViews();
        
        // Nhận dữ liệu ban đầu
        employee = (Employee) getIntent().getSerializableExtra("employee");
        index = getIntent().getIntExtra("index", -1);

        if (employee != null) {
            displayDetails();
        }

        btnBack.setOnClickListener(v -> finish());

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(DetailActivity.this, AddEditActivity.class);
            intent.putExtra("employee", employee);
            intent.putExtra("index", index);
            startActivityForResult(intent, REQUEST_CODE_EDIT);
        });

        btnDelete.setOnClickListener(v -> showDeleteConfirmDialog());
    }

    private void initViews() {
        tvDetailMa = findViewById(R.id.tvDetailMa);
        tvDetailTen = findViewById(R.id.tvDetailTen);
        tvDetailLoai = findViewById(R.id.tvDetailLoai);
        tvDetailLuongCB = findViewById(R.id.tvDetailLuongCB);
        tvDetailKhac = findViewById(R.id.tvDetailKhac);
        tvDetailTongLuong = findViewById(R.id.tvDetailTongLuong);
        btnEdit = findViewById(R.id.btnEdit);
        btnDelete = findViewById(R.id.btnDelete);
        btnBack = findViewById(R.id.btnBack);
    }

    private void displayDetails() {
        tvDetailMa.setText("Mã NV: " + employee.getMaNV());
        tvDetailTen.setText("Họ tên: " + employee.getHoTen());
        tvDetailLoai.setText("Loại nhân viên: " + employee.getLoaiNV());
        tvDetailLuongCB.setText("Lương cơ bản: " + String.format(Locale.getDefault(), "%,.0f VNĐ", employee.getLuongCoBan()));
        
        if (employee instanceof Staff) {
            tvDetailKhac.setText("Số ngày công: " + ((Staff) employee).getSoNgayCong() + " ngày");
        } else if (employee instanceof Manager) {
            tvDetailKhac.setText("Phụ cấp chức vụ: " + String.format(Locale.getDefault(), "%,.0f VNĐ", ((Manager) employee).getPhuCapChucVu()));
        } else if (employee instanceof Intern) {
            tvDetailKhac.setText("Số giờ làm việc: " + ((Intern) employee).getSoGioLam() + " giờ");
        }

        tvDetailTongLuong.setText("TỔNG LƯƠNG: " + String.format(Locale.getDefault(), "%,.0f VNĐ", employee.tinhLuong()));
    }

    private void showDeleteConfirmDialog() {
        new AlertDialog.Builder(this)
            .setTitle("Xác nhận xóa")
            .setMessage("Xóa nhân viên " + employee.getHoTen() + "?")
            .setPositiveButton("Xóa", (dialog, which) -> {
                Intent intent = new Intent();
                intent.putExtra("isDeleted", true);
                intent.putExtra("index", index);
                setResult(RESULT_OK, intent);
                finish();
            })
            .setNegativeButton("Hủy", null)
            .show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_EDIT && resultCode == RESULT_OK && data != null) {
            // Khi sửa xong ở AddEditActivity, cập nhật lại màn hình chi tiết
            employee = (Employee) data.getSerializableExtra("employee");
            displayDetails();
            
            // QUAN TRỌNG: Gửi kết quả mới nhất về MainActivity ngay lập tức
            setResult(RESULT_OK, data);
        }
    }
}
