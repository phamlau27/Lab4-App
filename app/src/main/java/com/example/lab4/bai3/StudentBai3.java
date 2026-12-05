package com.example.lab4.bai3;

import java.io.Serializable;

public class StudentBai3 implements Serializable {
    private int id;
    private String mssv;
    private String name;
    private String studentClass;
    private int avatarType; // 0: male, 1: female, 2: default
    private String phone;
    private String email;

    public StudentBai3() {
    }

    public StudentBai3(int id, String mssv, String name, String studentClass, int avatarType, String phone, String email) {
        this.id = id;
        this.mssv = mssv;
        this.name = name;
        this.studentClass = studentClass;
        this.avatarType = avatarType;
        this.phone = phone;
        this.email = email;
    }

    public StudentBai3(String mssv, String name, String studentClass, int avatarType, String phone, String email) {
        this.mssv = mssv;
        this.name = name;
        this.studentClass = studentClass;
        this.avatarType = avatarType;
        this.phone = phone;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMssv() {
        return mssv;
    }

    public void setMssv(String mssv) {
        this.mssv = mssv;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }

    public int getAvatarType() {
        return avatarType;
    }

    public void setAvatarType(int avatarType) {
        this.avatarType = avatarType;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}