package com.example.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SimpleInterest extends AppCompatActivity {

    EditText t1, t2, t3;
    Button b;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_simple_interest);
        t1 = findViewById(R.id.principal);
        t2 = findViewById(R.id.time);
        t3  = findViewById(R.id.rate);
        b = findViewById(R.id.btnmul);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double p = Double.parseDouble(t1.getText().toString());
                double t = Double.parseDouble(t2.getText().toString());
                double r = Double.parseDouble(t3.getText().toString());

                Intent i = new Intent(SimpleInterest.this, SiSecond.class);
                i.putExtra("Principal", p);
                i.putExtra("Time", t);
                i.putExtra("Rate", r);
                startActivity(i);
            }
        });
    }
}