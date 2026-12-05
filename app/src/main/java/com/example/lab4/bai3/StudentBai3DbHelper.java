package com.example.lab4.bai3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class StudentBai3DbHelper extends SQLiteOpenHelper {

    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NAME = "student_cardview_bai3.db";
    private static final String TABLE_STUDENTS = "students_bai3";

    private static final String KEY_ID = "id";
    private static final String KEY_MSSV = "mssv";
    private static final String KEY_NAME = "name";
    private static final String KEY_CLASS = "student_class";
    private static final String KEY_AVATAR = "avatar_type";
    private static final String KEY_PHONE = "phone";
    private static final String KEY_EMAIL = "email";

    public StudentBai3DbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_STUDENTS_TABLE = "CREATE TABLE " + TABLE_STUDENTS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_MSSV + " TEXT,"
                + KEY_NAME + " TEXT,"
                + KEY_CLASS + " TEXT,"
                + KEY_AVATAR + " INTEGER,"
                + KEY_PHONE + " TEXT,"
                + KEY_EMAIL + " TEXT" + ")";
        db.execSQL(CREATE_STUDENTS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STUDENTS);
        onCreate(db);
    }

    public long addStudent(StudentBai3 student) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_MSSV, student.getMssv());
        values.put(KEY_NAME, student.getName());
        values.put(KEY_CLASS, student.getStudentClass());
        values.put(KEY_AVATAR, student.getAvatarType());
        values.put(KEY_PHONE, student.getPhone());
        values.put(KEY_EMAIL, student.getEmail());

        long id = db.insert(TABLE_STUDENTS, null, values);
        db.close();
        return id;
    }

    public List<StudentBai3> getAllStudents() {
        List<StudentBai3> studentList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_STUDENTS + " ORDER BY " + KEY_ID + " DESC";

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                StudentBai3 student = new StudentBai3(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getInt(4),
                        cursor.getString(5),
                        cursor.getString(6)
                );
                studentList.add(student);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return studentList;
    }

    public int updateStudent(StudentBai3 student) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_MSSV, student.getMssv());
        values.put(KEY_NAME, student.getName());
        values.put(KEY_CLASS, student.getStudentClass());
        values.put(KEY_AVATAR, student.getAvatarType());
        values.put(KEY_PHONE, student.getPhone());
        values.put(KEY_EMAIL, student.getEmail());

        int result = db.update(TABLE_STUDENTS, values, KEY_ID + " = ?",
                new String[]{String.valueOf(student.getId())});
        db.close();
        return result;
    }

    public void deleteStudent(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_STUDENTS, KEY_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public int getStudentsCount() {
        String countQuery = "SELECT * FROM " + TABLE_STUDENTS;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(countQuery, null);
        int count = cursor.getCount();
        cursor.close();
        db.close();
        return count;
    }
}