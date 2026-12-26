package com.example.lab3;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SiSecond extends AppCompatActivity {

    TextView st, ct;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_si_second);
        st = findViewById(R.id.si);
        ct = findViewById(R.id.ci);

        double p = getIntent().getDoubleExtra("Principal", 0);
        double t = getIntent().getDoubleExtra("Time", 0);
        double r = getIntent().getDoubleExtra("Rate", 0);

        double si = (p*t*r)/100;
        double amt = p*Math.pow((1+r/100), t);
        double ci = amt - p;

        st.setText("Simple Interest = " +si);
        ct.setText("Compound Interest = " +ci);
    }
}