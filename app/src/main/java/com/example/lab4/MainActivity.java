package com.example.lab4;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab4.bai1.Bai1Activity;
import com.example.lab4.bai2.Bai2Activity;
import com.example.lab4.bai3.Bai3Activity;
import com.example.lab4.bai4.Bai4Activity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btn_cau1).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Bai1Activity.class)));

        findViewById(R.id.btn_cau2).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Bai2Activity.class)));

        findViewById(R.id.btn_cau3).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Bai3Activity.class)));

        findViewById(R.id.btn_cau4).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Bai4Activity.class)));
    }
}