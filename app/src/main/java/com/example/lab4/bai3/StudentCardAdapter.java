package com.example.lab4.bai3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab4.R;

import java.util.List;

public class StudentCardAdapter extends RecyclerView.Adapter<StudentCardAdapter.ViewHolder> {

    public interface OnStudentCardClickListener {
        void onStudentClick(StudentBai3 student);
        void onDeleteClick(StudentBai3 student);
    }

    private List<StudentBai3> studentList;
    private final OnStudentCardClickListener listener;

    public StudentCardAdapter(List<StudentBai3> studentList, OnStudentCardClickListener listener) {
        this.studentList = studentList;
        this.listener = listener;
    }

    public void setStudentList(List<StudentBai3> studentList) {
        this.studentList = studentList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student_card_bai3, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        StudentBai3 student = studentList.get(position);
        holder.tvName.setText(student.getName());
        holder.tvMssv.setText(student.getMssv());
        holder.tvClass.setText(student.getStudentClass());

        // Avatar handling
        if (student.getAvatarType() == 0) {
            holder.imgAvatar.setImageResource(R.drawable.ic_avatar_male);
        } else if (student.getAvatarType() == 1) {
            holder.imgAvatar.setImageResource(R.drawable.ic_avatar_female);
        } else {
            holder.imgAvatar.setImageResource(R.drawable.ic_student_avatar);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onStudentClick(student);
            }
        });

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteClick(student);
            }
        });
    }

    @Override
    public int getItemCount() {
        return studentList != null ? studentList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgAvatar;
        TextView tvName, tvMssv, tvClass;
        ImageButton btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgAvatar = itemView.findViewById(R.id.img_card_avatar_bai3);
            tvName = itemView.findViewById(R.id.tv_card_name_bai3);
            tvMssv = itemView.findViewById(R.id.tv_card_mssv_bai3);
            tvClass = itemView.findViewById(R.id.tv_card_class_bai3);
            btnDelete = itemView.findViewById(R.id.btn_card_delete_bai3);
        }
    }
}