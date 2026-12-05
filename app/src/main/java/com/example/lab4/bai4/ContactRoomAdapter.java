package com.example.lab4.bai4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab4.R;

import java.util.ArrayList;
import java.util.List;

public class ContactRoomAdapter extends RecyclerView.Adapter<ContactRoomAdapter.ViewHolder> {

    public interface OnRoomContactClickListener {
        void onContactClick(ContactEntity contact);
        void onDeleteClick(ContactEntity contact);
    }

    private List<ContactEntity> contactList = new ArrayList<>();
    private final OnRoomContactClickListener listener;

    public ContactRoomAdapter(OnRoomContactClickListener listener) {
        this.listener = listener;
    }

    public void setContactList(List<ContactEntity> contacts) {
        this.contactList = contacts != null ? contacts : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contact_bai4, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ContactEntity contact = contactList.get(position);
        holder.tvName.setText(contact.getName());
        holder.tvPhone.setText(contact.getPhoneNumber());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onContactClick(contact);
            }
        });

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteClick(contact);
            }
        });
    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPhone;
        ImageButton btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_room_name);
            tvPhone = itemView.findViewById(R.id.tv_room_phone);
            btnDelete = itemView.findViewById(R.id.btn_room_delete);
        }
    }
}