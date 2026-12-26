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

public class calculator extends AppCompatActivity{

    EditText t1, t2;
    TextView t;
    Button b1, b2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculator);
        t1 = findViewById(R.id.num1);
        t2 = findViewById(R.id.num2);
        b1 = findViewById(R.id.btnmul);
        b2 = findViewById(R.id.btndiv);
        t = findViewById(R.id.result);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double a = Double.parseDouble(t1.getText().toString());
                double b = Double.parseDouble(t2.getText().toString());
                t.setText("Multiplication: " +(a*b));
            }
        });
                b2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        double a = Double.parseDouble(t1.getText().toString());
                        double b = Double.parseDouble(t2.getText().toString());
                        if(b != 0) {
                            t.setText("Division: " + (a / b));
                        } else {
                            t.setText("Cannot divide by zero");
                        }
                    }
                });
    }
}