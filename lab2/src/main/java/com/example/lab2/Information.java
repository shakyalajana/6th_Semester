package com.example.lab2;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Information extends AppCompatActivity {

    EditText uname, add;
    RadioButton r1, r2;
    CheckBox c1, c2, c3;
    Button b;
    TextView res;
    Spinner sp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_information);
        uname = findViewById(R.id.name);
        add = findViewById(R.id.address);

        r1 = findViewById(R.id.male);
        r2 = findViewById(R.id.female);

        c1 = findViewById(R.id.chk1);
        c2 = findViewById(R.id.chk2);
        c3 = findViewById(R.id.chk3);

        b = findViewById(R.id.btn);
        res = findViewById(R.id.result);
        sp = findViewById(R.id.spinner1);
        String[] country = {"Nepal", "India", "China", "Japan", "Bhutan"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                country
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        sp.setAdapter(adapter);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String n = uname.getText().toString();
                String address = add.getText().toString();

                String hobbies = "";
                if (c1.isChecked()) {
                    hobbies += "Reading ";
                } if (c2.isChecked()) {
                    hobbies += "Playing ";
                } if (c3.isChecked()) {
                    hobbies += "Travelling ";
                }

                String gender = "";
                if (r1.isChecked()) {
                    gender = "Male";
                } else if (r2.isChecked()) {
                    gender = "Female";
                }

                String c = sp.getSelectedItem().toString();
                String result = "Personal Information\n\n" + "Name: " + n + "\n" + "Address: " + address + "\n" +
                        "Languages: " + hobbies + "\n" + "Gender: " + gender + "\nCountry: " +c;
                res.setText(result);
            }
        });
    }
}