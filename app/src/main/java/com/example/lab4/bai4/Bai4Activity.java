package com.example.lab4.bai4;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab4.R;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Bai4Activity extends AppCompatActivity implements ContactRoomAdapter.OnRoomContactClickListener {

    private ContactDao contactDao;
    private ContactRoomAdapter adapter;
    private ExecutorService executorService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai4);

        executorService = Executors.newSingleThreadExecutor();
        AppDatabase db = AppDatabase.getInstance(this);
        contactDao = db.contactDao();

        RecyclerView rvRoomContacts = findViewById(R.id.rv_room_contacts);
        rvRoomContacts.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ContactRoomAdapter(this);
        rvRoomContacts.setAdapter(adapter);

        // 1. Lắng nghe dữ liệu qua LiveData (Tự động cập nhật UI khi DB thay đổi - Section 5 PDF)
        contactDao.getAllContacts().observe(this, contacts -> {
            if (contacts != null) {
                adapter.setContactList(contacts);
                // Pre-populate sample contacts on background thread if DB is empty
                if (contacts.isEmpty()) {
                    populateSampleData();
                }
            }
        });

        // Back button
        findViewById(R.id.btn_back_bai4).setOnClickListener(v -> finish());

        // 2. Thêm dữ liệu (Phải chạy trên luồng phụ - Section 5 PDF)
        findViewById(R.id.fab_add_contact_bai4).setOnClickListener(v -> showContactDialog(null));
    }

    private void populateSampleData() {
        executorService.execute(() -> {
            contactDao.insert(new ContactEntity("User Room 1", "0901111222"));
            contactDao.insert(new ContactEntity("User Room 2", "0903333444"));
            contactDao.insert(new ContactEntity("User Room 3", "0905555666"));
        });
    }

    private void showContactDialog(@Nullable ContactEntity contactToEdit) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_contact_bai4, null);
        builder.setView(dialogView);

        TextView tvTitle = dialogView.findViewById(R.id.tv_dialog_title_bai4);
        EditText etName = dialogView.findViewById(R.id.et_room_name);
        EditText etPhone = dialogView.findViewById(R.id.et_room_phone);

        boolean isEdit = (contactToEdit != null);
        if (isEdit) {
            tvTitle.setText("Sửa Room Contact");
            etName.setText(contactToEdit.getName());
            etPhone.setText(contactToEdit.getPhoneNumber());
        } else {
            tvTitle.setText("Thêm Room Contact mới");
        }

        builder.setPositiveButton(isEdit ? "Cập nhật" : "Thêm", (dialog, which) -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ tên và số điện thoại!", Toast.LENGTH_SHORT).show();
                return;
            }

            executorService.execute(() -> {
                if (isEdit) {
                    contactToEdit.setName(name);
                    contactToEdit.setPhoneNumber(phone);
                    contactDao.update(contactToEdit);
                } else {
                    contactDao.insert(new ContactEntity(name, phone));
                }
            });

            Toast.makeText(this, isEdit ? "Đã cập nhật contact!" : "Đã thêm contact mới!", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Hủy", null);
        builder.show();
    }

    @Override
    public void onContactClick(ContactEntity contact) {
        showContactDialog(contact);
    }

    @Override
    public void onDeleteClick(ContactEntity contact) {
        new AlertDialog.Builder(this)
                .setTitle("Xóa Room Contact")
                .setMessage("Bạn có chắc chắn muốn xóa contact " + contact.getName() + "?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    executorService.execute(() -> contactDao.delete(contact));
                    Toast.makeText(this, "Đã xóa contact!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executorService != null) {
            executorService.shutdown();
        }
    }
}