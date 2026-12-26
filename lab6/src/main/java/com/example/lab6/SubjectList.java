package com.example.lab6;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SubjectList extends AppCompatActivity {

    ListView list;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_subject_list);
        list = findViewById(R.id.slist);
        String[] sub = {"Mobile Programming", "Digital Logic", "Microprocessor", "Probability and Statistics",
                "Operating System", "Dotnet Technology", "MIS and e-Business", "Accounting", "OOP in Java", "Web Technology"
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, sub);
        list.setAdapter(adapter);
    }
}