package com.example.lab4.bai3;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab4.R;

import java.util.List;

public class Bai3Activity extends AppCompatActivity implements StudentCardAdapter.OnStudentCardClickListener {

    private StudentBai3DbHelper db;
    private RecyclerView rvStudentsCard;
    private StudentCardAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai3);

        db = new StudentBai3DbHelper(this);
        rvStudentsCard = findViewById(R.id.rv_students_card_bai3);
        rvStudentsCard.setLayoutManager(new LinearLayoutManager(this));

        // Populate sample data if empty
        if (db.getStudentsCount() == 0) {
            db.addStudent(new StudentBai3("21521111", "Nguyễn Văn Nam", "KTPM2021", 0, "0912345678", "nam.nv@gmail.com"));
            db.addStudent(new StudentBai3("21522222", "Trần Thị Hoa", "KHMT2021", 1, "0923456789", "hoa.tt@gmail.com"));
            db.addStudent(new StudentBai3("21523333", "Lê Văn Tuấn", "HTTT2021", 0, "0934567890", "tuan.lv@gmail.com"));
            db.addStudent(new StudentBai3("21524444", "Phạm Mai Anh", "MMT2021", 1, "0945678901", "anh.pm@gmail.com"));
        }

        findViewById(R.id.btn_back_bai3).setOnClickListener(v -> finish());
        findViewById(R.id.fab_add_student_bai3).setOnClickListener(v -> showAddDialog());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        List<StudentBai3> list = db.getAllStudents();
        if (adapter == null) {
            adapter = new StudentCardAdapter(list, this);
            rvStudentsCard.setAdapter(adapter);
        } else {
            adapter.setStudentList(list);
        }
    }

    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_student_bai3, null);
        builder.setView(dialogView);

        RadioButton rbMale = dialogView.findViewById(R.id.rb_avatar_male);
        RadioButton rbFemale = dialogView.findViewById(R.id.rb_avatar_female);

        EditText etMssv = dialogView.findViewById(R.id.et_add_mssv_bai3);
        EditText etName = dialogView.findViewById(R.id.et_add_name_bai3);
        EditText etClass = dialogView.findViewById(R.id.et_add_class_bai3);
        EditText etPhone = dialogView.findViewById(R.id.et_add_phone_bai3);
        EditText etEmail = dialogView.findViewById(R.id.et_add_email_bai3);

        builder.setPositiveButton("Thêm", (dialog, which) -> {
            String mssv = etMssv.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String studentClass = etClass.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String email = etEmail.getText().toString().trim();

            if (mssv.isEmpty() || name.isEmpty() || studentClass.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ MSSV, Họ tên và Lớp!", Toast.LENGTH_SHORT).show();
                return;
            }

            int avatarType = 2; // default
            if (rbMale.isChecked()) avatarType = 0;
            else if (rbFemale.isChecked()) avatarType = 1;

            StudentBai3 newStudent = new StudentBai3(mssv, name, studentClass, avatarType, phone, email);
            db.addStudent(newStudent);
            Toast.makeText(this, "Thêm sinh viên thành công!", Toast.LENGTH_SHORT).show();
            loadData();
        });

        builder.setNegativeButton("Hủy", null);
        builder.show();
    }

    @Override
    public void onStudentClick(StudentBai3 student) {
        Intent intent = new Intent(this, Bai3DetailActivity.class);
        intent.putExtra("student_bai3", student);
        startActivity(intent);
    }

    @Override
    public void onDeleteClick(StudentBai3 student) {
        new AlertDialog.Builder(this)
                .setTitle("Xóa sinh viên")
                .setMessage("Bạn có chắc chắn muốn xóa sinh viên " + student.getName() + "?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    db.deleteStudent(student.getId());
                    Toast.makeText(this, "Đã xóa sinh viên!", Toast.LENGTH_SHORT).show();
                    loadData();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}