package com.example.lab4;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;


public class RectInputFragment extends Fragment {
    EditText t1, t2, t3;
    Button b1;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_rect_input, container, false);
        t1 = v.findViewById(R.id.rlength);
        t2 = v.findViewById(R.id.rwidth);
        t3 = v.findViewById(R.id.rheight);
        b1 = v.findViewById(R.id.btnCalculate);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int l = Integer.parseInt(t1.getText().toString());
                int w = Integer.parseInt(t2.getText().toString());
                int h = Integer.parseInt(t3.getText().toString());

                int area = 2*(l*w + w*h + h*l);
                int volume = l*w*h;

                Bundle b = new Bundle();
                b.putInt("Area", area);
                b.putInt("Volume", volume);

                RectOutFragment out = new RectOutFragment();
                out.setArguments(b);
                FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
                ft.replace(R.id.result, out);
                ft.commit();
            }
        });
        return v;
    }
}