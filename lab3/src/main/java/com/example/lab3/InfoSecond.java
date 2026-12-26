package com.example.lab3;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class InfoSecond extends AppCompatActivity {

    TextView tname, tadd, tgender, thobbies, tprogram;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_info_second);
        tname = findViewById(R.id.iname);
        tadd = findViewById(R.id.iaddress);
        tgender = findViewById(R.id.igender);
        thobbies = findViewById(R.id.ihobbies);
        tprogram = findViewById(R.id.iprogram);

        String name = getIntent().getStringExtra("Name");
        String add = getIntent().getStringExtra("Address");
        String gender = getIntent().getStringExtra("Gender");
        String hobbies = getIntent().getStringExtra("Hobbies");
        String program = getIntent().getStringExtra("Program");

        tname.setText("Name: " +name);
        tadd.setText("Address: " +add);
        tgender.setText("Gender: " +gender);
        thobbies.setText("Hobbies: " +hobbies);
        tprogram.setText("Program: " +program);


    }
}