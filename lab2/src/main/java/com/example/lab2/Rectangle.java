package com.example.lab2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Rectangle extends AppCompatActivity {

    EditText length, breadth;;
    Button area, peri;
    TextView res;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rectangle);
        length = findViewById(R.id.length);
        breadth = findViewById(R.id.breadth);
        area = findViewById(R.id.btnarea);
        peri = findViewById(R.id.btnperi);
        res = findViewById(R.id.result);
        area.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double l = Double.parseDouble(length.getText().toString());
                double b = Double.parseDouble(breadth.getText().toString());
                res.setText("Area of a rectangle: " +(l*b));
            }
        });

        peri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double l = Double.parseDouble(length.getText().toString());
                double b = Double.parseDouble(breadth.getText().toString());
                res.setText("Perimeter of a rectangle: " +(2 * (l*b)));
            }
        });

    }
}