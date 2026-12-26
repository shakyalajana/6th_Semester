package com.example.lab4;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;


public class ProfitCalc extends Fragment {

    EditText t1, t2;
    Button b;
    TextView tv;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_profit_calc, container, false);
        t1=v.findViewById(R.id.sp);
        t2 = v.findViewById(R.id.cp);
        b = v.findViewById(R.id.btn);
        tv = v.findViewById(R.id.res);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double sp = Double.parseDouble(t1.getText().toString());
                double cp = Double.parseDouble(t2.getText().toString());
                if(sp>=cp)
                {
                    double pl = ((sp-cp)/cp) * 100;
                    tv.setText("Profit: " +pl);
                } else {
                    double l = ((cp-sp)/cp) * 100;
                    tv.setText("Loss: " +l);
                }
            }
        });
        return v;
    }
}