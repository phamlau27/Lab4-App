package com.example.lab4.bai2;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab4.R;

import java.util.List;

public class Bai2Activity extends AppCompatActivity implements StudentAdapter.OnStudentClickListener {

    private StudentDbHelper db;
    private RecyclerView rvStudents;
    private StudentAdapter adapter;
    private EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai2);

        db = new StudentDbHelper(this);
        rvStudents = findViewById(R.id.rv_students_bai2);
        etSearch = findViewById(R.id.et_search_bai2);

        rvStudents.setLayoutManager(new LinearLayoutManager(this));

        // Populate initial sample data if empty
        if (db.getStudentsCount() == 0) {
            db.addStudent(new Student("21520001", "Nguyễn Văn An", "KTPM2021", "0901234567", "an.nv@gmail.com"));
            db.addStudent(new Student("21520002", "Trần Thị Bình", "KHMT2021", "0902345678", "binh.tt@gmail.com"));
            db.addStudent(new Student("21520003", "Lê Hoàng Cường", "HTTT2021", "0903456789", "cuong.lh@gmail.com"));
            db.addStudent(new Student("21520004", "Phạm Minh Dũng", "MMT2021", "0904567890", "dung.pm@gmail.com"));
        }

        findViewById(R.id.btn_back_bai2).setOnClickListener(v -> finish());
        findViewById(R.id.fab_add_student_bai2).setOnClickListener(v -> showAddStudentDialog());

        // Search text watcher
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterStudents(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        List<Student> students = db.getAllStudents();
        if (adapter == null) {
            adapter = new StudentAdapter(students, this);
            rvStudents.setAdapter(adapter);
        } else {
            adapter.setStudentList(students);
        }
    }

    private void filterStudents(String query) {
        List<Student> filteredList;
        if (query.trim().isEmpty()) {
            filteredList = db.getAllStudents();
        } else {
            filteredList = db.searchStudents(query.trim());
        }
        if (adapter != null) {
            adapter.setStudentList(filteredList);
        }
    }

    private void showAddStudentDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_student_bai2, null);
        builder.setView(dialogView);

        EditText etMssv = dialogView.findViewById(R.id.et_add_mssv_bai2);
        EditText etName = dialogView.findViewById(R.id.et_add_name_bai2);
        EditText etClass = dialogView.findViewById(R.id.et_add_class_bai2);
        EditText etPhone = dialogView.findViewById(R.id.et_add_phone_bai2);
        EditText etEmail = dialogView.findViewById(R.id.et_add_email_bai2);

        builder.setPositiveButton("Thêm", (dialog, which) -> {
            String mssv = etMssv.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String studentClass = etClass.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String email = etEmail.getText().toString().trim();

            if (mssv.isEmpty() || name.isEmpty() || studentClass.isEmpty()) {
                Toast.makeText(Bai2Activity.this, "Vui lòng nhập MSSV, Họ tên và Lớp!", Toast.LENGTH_SHORT).show();
                return;
            }

            Student newStudent = new Student(mssv, name, studentClass, phone, email);
            db.addStudent(newStudent);
            Toast.makeText(Bai2Activity.this, "Thêm sinh viên thành công!", Toast.LENGTH_SHORT).show();
            loadData();
        });

        builder.setNegativeButton("Hủy", null);
        builder.show();
    }

    @Override
    public void onStudentClick(Student student) {
        // Open Detail Activity (Section 2.3 requirement)
        Intent intent = new Intent(this, Bai2DetailActivity.class);
        intent.putExtra("student", student);
        startActivity(intent);
    }

    @Override
    public void onDeleteClick(Student student) {
        new AlertDialog.Builder(this)
                .setTitle("Xóa sinh viên")
                .setMessage("Bạn có chắc chắn muốn xóa sinh viên " + student.getName() + " (MSSV: " + student.getMssv() + ")?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    db.deleteStudent(student.getId());
                    Toast.makeText(Bai2Activity.this, "Đã xóa sinh viên!", Toast.LENGTH_SHORT).show();
                    loadData();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}