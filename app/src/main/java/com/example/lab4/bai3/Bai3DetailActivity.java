package com.example.lab4.bai3;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab4.R;

public class Bai3DetailActivity extends AppCompatActivity {

    private StudentBai3 student;
    private StudentBai3DbHelper db;

    private ImageView imgAvatar;
    private TextView tvTitleName, tvTitleMssv;
    private EditText etMssv, etName, etClass, etPhone, etEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai3_detail);

        db = new StudentBai3DbHelper(this);

        imgAvatar = findViewById(R.id.img_detail_avatar_bai3);
        tvTitleName = findViewById(R.id.tv_detail_title_name_bai3);
        tvTitleMssv = findViewById(R.id.tv_detail_title_mssv_bai3);

        etMssv = findViewById(R.id.et_detail_mssv_bai3);
        etName = findViewById(R.id.et_detail_name_bai3);
        etClass = findViewById(R.id.et_detail_class_bai3);
        etPhone = findViewById(R.id.et_detail_phone_bai3);
        etEmail = findViewById(R.id.et_detail_email_bai3);

        if (getIntent() != null && getIntent().hasExtra("student_bai3")) {
            student = (StudentBai3) getIntent().getSerializableExtra("student_bai3");
        }

        if (student != null) {
            tvTitleName.setText(student.getName());
            tvTitleMssv.setText("MSSV: " + student.getMssv());

            etMssv.setText(student.getMssv());
            etName.setText(student.getName());
            etClass.setText(student.getStudentClass());
            etPhone.setText(student.getPhone());
            etEmail.setText(student.getEmail());

            if (student.getAvatarType() == 0) {
                imgAvatar.setImageResource(R.drawable.ic_avatar_male);
            } else if (student.getAvatarType() == 1) {
                imgAvatar.setImageResource(R.drawable.ic_avatar_female);
            } else {
                imgAvatar.setImageResource(R.drawable.ic_student_avatar);
            }
        }

        findViewById(R.id.btn_detail_back_bai3).setOnClickListener(v -> finish());

        // Save
        findViewById(R.id.btn_detail_save_bai3).setOnClickListener(v -> {
            if (student == null) return;

            String mssv = etMssv.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String studentClass = etClass.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String email = etEmail.getText().toString().trim();

            if (mssv.isEmpty() || name.isEmpty() || studentClass.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ MSSV, Họ tên và Lớp!", Toast.LENGTH_SHORT).show();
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

        // Delete
        findViewById(R.id.btn_detail_delete_bai3).setOnClickListener(v -> {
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