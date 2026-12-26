package com.example.lab3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class BMICalculator extends AppCompatActivity {

    EditText t1, t2;
    Button b;
    TextView t;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bmicalculator);
        t1 = findViewById(R.id.weight);
        t2 = findViewById(R.id.height);
        b = findViewById(R.id.btnbmi);
        t = findViewById(R.id.bmires);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String w = t1.getText().toString();
                String h = t2.getText().toString();
                double bweight = Double.parseDouble(w);
                double bheight = Double.parseDouble(h);
                bheight = bheight / 100;
                double bmi = bweight / (bheight * bheight);
                if (bmi < 18.5) {
                    t.setText("Underweight: " +bmi);
                    //Toast.makeText(BMICalculator.this, "Underweight: " + bmi, Toast.LENGTH_SHORT).show();

                } else if (bmi < 25) {
                    t.setText("Healthy Weight: " +bmi);
                    //Toast.makeText(BMICalculator.this, "Healthy Weight: " + bmi, Toast.LENGTH_SHORT).show();

                } else if (bmi < 30) {
                    t.setText("Overweight: " +bmi);
                    //Toast.makeText(BMICalculator.this, "Overweight: " + bmi, Toast.LENGTH_SHORT).show();

                } else {
                    t.setText("Obese: " +bmi);
                    //Toast.makeText(BMICalculator.this, "Obese: " + bmi, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}