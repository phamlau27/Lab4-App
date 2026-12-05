package com.example.lab4.bai2;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab4.R;

public class Bai2DetailActivity extends AppCompatActivity {

    private Student student;
    private StudentDbHelper db;

    private EditText etMssv, etName, etClass, etPhone, etEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai2_detail);

        db = new StudentDbHelper(this);

        etMssv = findViewById(R.id.et_detail_mssv_bai2);
        etName = findViewById(R.id.et_detail_name_bai2);
        etClass = findViewById(R.id.et_detail_class_bai2);
        etPhone = findViewById(R.id.et_detail_phone_bai2);
        etEmail = findViewById(R.id.et_detail_email_bai2);

        if (getIntent() != null && getIntent().hasExtra("student")) {
            student = (Student) getIntent().getSerializableExtra("student");
        }

        if (student != null) {
            etMssv.setText(student.getMssv());
            etName.setText(student.getName());
            etClass.setText(student.getStudentClass());
            etPhone.setText(student.getPhone());
            etEmail.setText(student.getEmail());
        }

        findViewById(R.id.btn_detail_back_bai2).setOnClickListener(v -> finish());

        // Save button
        findViewById(R.id.btn_detail_save_bai2).setOnClickListener(v -> {
            if (student == null) return;

            String mssv = etMssv.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String studentClass = etClass.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String email = etEmail.getText().toString().trim();

            if (mssv.isEmpty() || name.isEmpty() || studentClass.isEmpty()) {
                Toast.makeText(this, "Vui lòng điền đủ MSSV, Họ tên và Lớp!", Toast.LENGTH_SHORT).show();
                return;
            }

            student.setMssv(mssv);
            student.setName(name);
            student.setStudentClass(studentClass);
            student.setPhone(phone);
            student.setEmail(email);

            db.updateStudent(student);
            Toast.makeText(this, "Đã cập nhật thông tin sinh viên!", Toast.LENGTH_SHORT).show();
            finish();
        });

        // Delete button
        findViewById(R.id.btn_detail_delete_bai2).setOnClickListener(v -> {
            if (student == null) return;

            new AlertDialog.Builder(this)
                    .setTitle("Xóa sinh viên")
                    .setMessage("Bạn có chắc chắn muốn xóa sinh viên " + student.getName() + "?")
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        db.deleteStudent(student.getId());
                        Toast.makeText(this, "Đã xóa sinh viên!", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        });
    }
}