package com.example.lab5;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class FactCubeDialog extends AppCompatActivity {

    Button b;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fact_cube_dialog);
        b = findViewById(R.id.btncalc);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(FactCubeDialog.this);
                builder.setTitle("Factorial and Cube Alert");
                builder.setMessage("Enter any positive number ");
                builder.setCancelable(true);
                EditText et = new EditText(FactCubeDialog.this);
                builder.setView(et);

                builder.setPositiveButton("Fact and Cube", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        int f = 1;
                        int n = Integer.parseInt(et.getText().toString());
                        for(int j =1; j<=n; j++) {
                            f = f * j;
                        }

                        int c = 1;
                        for(int k=1; k<=n; k++)
                        {
                            c = k*k*k;
                        }
                        Toast.makeText(FactCubeDialog.this, "Factorial: " +f, Toast.LENGTH_SHORT).show();
                        Toast.makeText(FactCubeDialog.this, "Cube: " +c, Toast.LENGTH_SHORT).show();

                    }
                });

                AlertDialog alert = builder.create();
                alert.show();
            }
        });
    }
}