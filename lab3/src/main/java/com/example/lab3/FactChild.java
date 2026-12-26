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

public class FactChild extends AppCompatActivity {

    EditText t1;
    Button b;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fact_child);
        t1 = findViewById(R.id.num);
        b = findViewById(R.id.btncalc);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int n = Integer.parseInt(t1.getText().toString());
                int fact = 1;
                for(int i =1; i<=n; i++)
                {
                    fact *= i;
                }

                Intent intent = new Intent();
                intent.putExtra("RESULT", fact);
                setResult(RESULT_OK, intent);
                finish();
            }

        });
    }
}