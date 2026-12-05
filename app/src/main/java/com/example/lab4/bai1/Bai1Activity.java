package com.example.lab4.bai1;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab4.R;

import java.util.List;

public class Bai1Activity extends AppCompatActivity {

    private DatabaseHandler db;
    private ListView lvContacts;
    private ContactAdapter adapter;
    private List<Contact> contactList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai1);

        db = new DatabaseHandler(this);
        lvContacts = findViewById(R.id.lv_contacts);

        // Populate initial sample data if empty (Section 2.2.c)
        if (db.getContactsCount() == 0) {
            db.addContact(new Contact("Ravi", "9100000000"));
            db.addContact(new Contact("Srinivas", "9199999999"));
            db.addContact(new Contact("Tommy", "9522222222"));
            db.addContact(new Contact("Karthik", "9533333333"));
        }

        loadData();

        // Back button
        findViewById(R.id.btn_back_bai1).setOnClickListener(v -> finish());

        // FAB Add
        findViewById(R.id.fab_add_contact).setOnClickListener(v -> showContactDialog(null));

        // Long click to delete contact (Section 2.2 requirement)
        lvContacts.setOnItemLongClickListener((parent, view, position, id) -> {
            Contact selectedContact = contactList.get(position);
            new AlertDialog.Builder(Bai1Activity.this)
                    .setTitle("Xóa Contact")
                    .setMessage("Bạn có chắc chắn muốn xóa contact: " + selectedContact.getName() + "?")
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        db.deleteContact(selectedContact);
                        Toast.makeText(Bai1Activity.this, "Đã xóa contact!", Toast.LENGTH_SHORT).show();
                        loadData();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
            return true;
        });

        // Click to view/edit contact
        lvContacts.setOnItemClickListener((parent, view, position, id) -> {
            Contact selectedContact = contactList.get(position);
            showContactDialog(selectedContact);
        });
    }

    private void loadData() {
        contactList = db.getAllContacts();
        adapter = new ContactAdapter(this, contactList);
        lvContacts.setAdapter(adapter);
    }

    private void showContactDialog(@Nullable Contact contactToEdit) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_contact_bai1, null);
        builder.setView(dialogView);

        TextView tvTitle = dialogView.findViewById(R.id.tv_dialog_title);
        EditText etName = dialogView.findViewById(R.id.et_contact_name);
        EditText etPhone = dialogView.findViewById(R.id.et_contact_phone);

        boolean isEdit = (contactToEdit != null);
        if (isEdit) {
            tvTitle.setText("Sửa Contact");
            etName.setText(contactToEdit.getName());
            etPhone.setText(contactToEdit.getPhoneNumber());
        } else {
            tvTitle.setText("Thêm Contact mới");
        }

        builder.setPositiveButton(isEdit ? "Cập nhật" : "Thêm", (dialog, which) -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(Bai1Activity.this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (isEdit) {
                contactToEdit.setName(name);
                contactToEdit.setPhoneNumber(phone);
                db.updateContact(contactToEdit);
                Toast.makeText(Bai1Activity.this, "Cập nhật contact thành công!", Toast.LENGTH_SHORT).show();
            } else {
                db.addContact(new Contact(name, phone));
                Toast.makeText(Bai1Activity.this, "Thêm contact mới thành công!", Toast.LENGTH_SHORT).show();
            }

            loadData();
        });

        builder.setNegativeButton("Hủy", null);
        builder.show();
    }

    // Custom ArrayAdapter for ListView
    private class ContactAdapter extends ArrayAdapter<Contact> {

        public ContactAdapter(@NonNull Context context, @NonNull List<Contact> contacts) {
            super(context, 0, contacts);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_contact_bai1, parent, false);
            }

            Contact contact = getItem(position);
            if (contact != null) {
                TextView tvName = convertView.findViewById(R.id.tv_contact_name);
                TextView tvPhone = convertView.findViewById(R.id.tv_contact_phone);
                View btnEdit = convertView.findViewById(R.id.btn_edit_contact);

                tvName.setText(contact.getName());
                tvPhone.setText(contact.getPhoneNumber());

                btnEdit.setOnClickListener(v -> showContactDialog(contact));
            }

            return convertView;
        }
    }
}