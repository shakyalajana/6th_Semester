package com.example.lab5;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SIDialog extends AppCompatActivity {

    Button btn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sidialog);
        btn = findViewById(R.id.sid);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(SIDialog.this);
                builder.setTitle("Simple Interest");
                builder.setCancelable(true);

                LayoutInflater inflater = getLayoutInflater();
                View v1 = inflater.inflate(R.layout.si_layout, null);
                builder.setView(v1);

                EditText t1 = v1.findViewById(R.id.principal);
                EditText t2 = v1.findViewById(R.id.time);
                EditText t3 = v1.findViewById(R.id.rate);
                Button b = v1.findViewById(R.id.btnsi);
                TextView tv = v1.findViewById(R.id.sires);

                b.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        int p = Integer.parseInt(t1.getText().toString());
                        int t = Integer.parseInt(t2.getText().toString());
                        int r = Integer.parseInt(t3.getText().toString());

                        int si = (p*t*r)/100;

                        tv.setText("Simple Interest: " +si);
                    }
                });


                AlertDialog alert = builder.create();
                alert.show();
            }
        });
    }
}