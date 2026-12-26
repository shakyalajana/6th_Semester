package com.example.lab6;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class StudentList extends AppCompatActivity {

    ListView list;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_student_list);
        list = findViewById(R.id.stlist);

        String[] roll = {"101", "101", "101", "101", "101", "101", "101", "101", "101", "101"};
        String[] name = {"Ram", "Hari", "Shyam", "Rita", "Rima", "Nisha", "Kush", "Laxman", "Seema", "Hira"};
        String[] addresses = {"Patan", "KTM", "Patan", "BKT", "Lalitpur", "BKT", "KTM", "BKT", "Patan", "KTM"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, name);
        list.setAdapter(adapter);

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                AlertDialog.Builder builder = new AlertDialog.Builder(StudentList.this);
                builder.setCancelable(true);

                View v = getLayoutInflater().inflate(R.layout.student_layout, null);
                builder.setView(v);

                TextView rollTv = v.findViewById(R.id.roll);
                TextView nameTv = v.findViewById(R.id.name);
                TextView addressTv = v.findViewById(R.id.address);

                rollTv.setText("Roll No: " + roll[i]);
                nameTv.setText("Name: " + name[i]);
                addressTv.setText("Address: " + addresses[i]);

                builder.setPositiveButton("OK", null);
                builder.show();
            }
        });
    }
}