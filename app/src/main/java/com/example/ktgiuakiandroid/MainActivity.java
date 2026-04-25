package com.example.ktgiuakiandroid;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText edtSearch;
    private Spinner spinnerFilter;
    private Button btnSort;
    private ListView lvEmployees;
    private FloatingActionButton fabAdd;

    private List<Employee> employeeList;
    private List<Employee> displayList;
    private EmployeeAdapter adapter;

    private final int REQUEST_CODE_DETAILS = 103;
    private final int REQUEST_CODE_ADD = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initData();
        initViews();
        setupListView();
        setupFilter();
        setupSearch();

        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
            startActivityForResult(intent, REQUEST_CODE_ADD);
        });

        btnSort.setOnClickListener(v -> {
            Collections.sort(displayList, (e1, e2) -> Double.compare(e2.tinhLuong(), e1.tinhLuong()));
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Đã sắp xếp lương giảm dần", Toast.LENGTH_SHORT).show();
        });
    }

    private void initData() {
        employeeList = new ArrayList<>();
        employeeList.add(new Staff("NV01", "Nguyễn Văn A", 10000000, 26));
        employeeList.add(new Manager("NV02", "Trần Thị B", 15000000, 5000000));
        employeeList.add(new Intern("NV03", "Lê Văn C", 0, 100));
        displayList = new ArrayList<>(employeeList);
    }

    private void initViews() {
        edtSearch = findViewById(R.id.edtSearch);
        spinnerFilter = findViewById(R.id.spinnerFilter);
        btnSort = findViewById(R.id.btnSort);
        lvEmployees = findViewById(R.id.lvEmployees);
        fabAdd = findViewById(R.id.fabAdd);
    }

    private void setupListView() {
        adapter = new EmployeeAdapter(this, R.layout.item_employee, displayList);
        lvEmployees.setAdapter(adapter);

        // Click để xem chi tiết (Màn hình 3)
        lvEmployees.setOnItemClickListener((parent, view, position, id) -> {
            Employee selectedEmp = displayList.get(position);
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("employee", selectedEmp);
            intent.putExtra("index", employeeList.indexOf(selectedEmp));
            startActivityForResult(intent, REQUEST_CODE_DETAILS);
        });
    }

    private void setupFilter() {
        String[] filters = {"Tất cả", "Staff", "Manager", "Intern"};
        ArrayAdapter<String> filterAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, filters);
        filterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFilter.setAdapter(filterAdapter);

        spinnerFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filterData();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupSearch() {
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterData();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filterData() {
        String query = edtSearch.getText().toString().toLowerCase().trim();
        String typeFilter = spinnerFilter.getSelectedItem().toString();

        displayList.clear();
        for (Employee e : employeeList) {
            boolean matchesName = e.getHoTen().toLowerCase().contains(query);
            boolean matchesType = typeFilter.equals("Tất cả") || e.getLoaiNV().equals(typeFilter);

            if (matchesName && matchesType) {
                displayList.add(e);
            }
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            if (data.getBooleanExtra("isDeleted", false)) {
                // Xử lý Xóa
                int index = data.getIntExtra("index", -1);
                if (index != -1) {
                    employeeList.remove(index);
                    Toast.makeText(this, "Đã xóa nhân viên", Toast.LENGTH_SHORT).show();
                }
            } else {
                // Xử lý Thêm hoặc Sửa
                Employee emp = (Employee) data.getSerializableExtra("employee");
                int index = data.getIntExtra("index", -1);

                if (index == -1) {
                    employeeList.add(emp);
                    Toast.makeText(this, "Đã thêm nhân viên", Toast.LENGTH_SHORT).show();
                } else {
                    employeeList.set(index, emp);
                    Toast.makeText(this, "Đã cập nhật thông tin", Toast.LENGTH_SHORT).show();
                }
            }
            filterData();
        }
    }
}
