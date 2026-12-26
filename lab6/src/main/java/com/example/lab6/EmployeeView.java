package com.example.lab6;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class EmployeeView extends AppCompatActivity {

    RecyclerView rv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_employee_view);
        rv = findViewById(R.id.rview);

        int[] eid = {101, 102, 103, 104, 105};
        String[] name = {"Kushal", "Hari", "Surya", "Suraj", "Anil"};
        String[] add = {"Lalitpur", "Kathmandu", "Thaiba", "Bhaktapur", "Patan"};
        int[] sal = {47000, 35000, 55000, 39000, 65000};

        LinearLayoutManager manager = new LinearLayoutManager(this);
        rv.setLayoutManager(manager);

        EmployeeAdapter adapter = new EmployeeAdapter(this, eid, name, add, sal);
        rv.setAdapter(adapter);
    }
}