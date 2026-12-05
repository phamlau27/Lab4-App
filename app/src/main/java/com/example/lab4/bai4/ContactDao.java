package com.example.lab4.bai4;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ContactDao {
    @Insert
    void insert(ContactEntity contact);

    @Update
    void update(ContactEntity contact);

    @Delete
    void delete(ContactEntity contact);

    @Query("SELECT * FROM contacts_bai4 ORDER BY id DESC")
    LiveData<List<ContactEntity>> getAllContacts();

    @Query("SELECT COUNT(*) FROM contacts_bai4")
    int getCount();

    @Query("DELETE FROM contacts_bai4")
    void deleteAll();
}