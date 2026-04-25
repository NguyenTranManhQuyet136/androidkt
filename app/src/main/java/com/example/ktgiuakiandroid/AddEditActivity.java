package com.example.ktgiuakiandroid;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

/**
 * Màn hình Thêm/Sửa nhân viên
 */
public class AddEditActivity extends AppCompatActivity {

    private TextView tvTitle;
    private Spinner spinnerType;
    private EditText edtMaNV, edtHoTen, edtLuongCB, edtNgayCong, edtPhuCap, edtGioLam;
    private LinearLayout layoutStaff, layoutManager, layoutIntern;
    private Button btnSave;

    private String[] types = {"Staff", "Manager", "Intern"};
    private int selectedTypePosition = 0;
    private Employee currentEmployee = null;
    private int employeeIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        initViews();
        setupSpinner();

        // Nhận dữ liệu nếu là sửa
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("employee")) {
            currentEmployee = (Employee) intent.getSerializableExtra("employee");
            employeeIndex = intent.getIntExtra("index", -1);
            tvTitle.setText("CẬP NHẬT NHÂN VIÊN");
            fillData();
        }

        btnSave.setOnClickListener(v -> saveEmployee());
    }

    private void initViews() {
        tvTitle = findViewById(R.id.tvTitle);
        spinnerType = findViewById(R.id.spinnerType);
        edtMaNV = findViewById(R.id.edtMaNV);
        edtHoTen = findViewById(R.id.edtHoTen);
        edtLuongCB = findViewById(R.id.edtLuongCB);
        edtNgayCong = findViewById(R.id.edtNgayCong);
        edtPhuCap = findViewById(R.id.edtPhuCap);
        edtGioLam = findViewById(R.id.edtGioLam);
        layoutStaff = findViewById(R.id.layoutStaff);
        layoutManager = findViewById(R.id.layoutManager);
        layoutIntern = findViewById(R.id.layoutIntern);
        btnSave = findViewById(R.id.btnSave);
    }

    private void setupSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, types);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(adapter);

        spinnerType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedTypePosition = position;
                updateVisibility(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void updateVisibility(int position) {
        layoutStaff.setVisibility(View.GONE);
        layoutManager.setVisibility(View.GONE);
        layoutIntern.setVisibility(View.GONE);

        if (position == 0) layoutStaff.setVisibility(View.VISIBLE);
        else if (position == 1) layoutManager.setVisibility(View.VISIBLE);
        else if (position == 2) layoutIntern.setVisibility(View.VISIBLE);
    }

    private void fillData() {
        if (currentEmployee == null) return;

        edtMaNV.setText(currentEmployee.getMaNV());
        edtHoTen.setText(currentEmployee.getHoTen());
        
        // Sửa lỗi hiển thị "E" (scientific notation) bằng cách format số nguyên
        edtLuongCB.setText(String.format(Locale.US, "%.0f", currentEmployee.getLuongCoBan()));
        
        edtMaNV.setEnabled(true);
        spinnerType.setEnabled(true);

        if (currentEmployee instanceof Staff) {
            spinnerType.setSelection(0);
            selectedTypePosition = 0;
            edtNgayCong.setText(String.valueOf(((Staff) currentEmployee).getSoNgayCong()));
            updateVisibility(0);
        } else if (currentEmployee instanceof Manager) {
            spinnerType.setSelection(1);
            selectedTypePosition = 1;
            edtPhuCap.setText(String.format(Locale.US, "%.0f", ((Manager) currentEmployee).getPhuCapChucVu()));
            updateVisibility(1);
        } else if (currentEmployee instanceof Intern) {
            spinnerType.setSelection(2);
            selectedTypePosition = 2;
            edtGioLam.setText(String.valueOf(((Intern) currentEmployee).getSoGioLam()));
            updateVisibility(2);
        }
    }

    private void saveEmployee() {
        String ma = edtMaNV.getText().toString().trim();
        String ten = edtHoTen.getText().toString().trim();
        String luongStr = edtLuongCB.getText().toString().trim();

        if (ma.isEmpty() || ten.isEmpty() || luongStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        double luongCB;
        try {
            luongCB = Double.parseDouble(luongStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Lương cơ bản không hợp lệ", Toast.LENGTH_SHORT).show();
            return;
        }

        Employee emp = null;
        if (selectedTypePosition == 0) {
            String ncStr = edtNgayCong.getText().toString().trim();
            int nc = ncStr.isEmpty() ? 0 : Integer.parseInt(ncStr);
            emp = new Staff(ma, ten, luongCB, nc);
        } else if (selectedTypePosition == 1) {
            String pcStr = edtPhuCap.getText().toString().trim();
            double pc = pcStr.isEmpty() ? 0 : Double.parseDouble(pcStr);
            emp = new Manager(ma, ten, luongCB, pc);
        } else if (selectedTypePosition == 2) {
            String glStr = edtGioLam.getText().toString().trim();
            int gl = glStr.isEmpty() ? 0 : Integer.parseInt(glStr);
            emp = new Intern(ma, ten, luongCB, gl);
        }

        if (emp != null) {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("employee", emp);
            resultIntent.putExtra("index", employeeIndex);
            setResult(RESULT_OK, resultIntent);
            finish();
        }
    }
}
