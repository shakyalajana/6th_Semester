package com.example.lab4;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


public class RectOutFragment extends Fragment {

    TextView tv1, tv2;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v1 = inflater.inflate(R.layout.fragment_rect_out, container, false);
        tv1 = v1.findViewById(R.id.rarea);
        tv2 = v1.findViewById(R.id.rvolume);

        Bundle bn = new Bundle();
        int area = bn.getInt("Area");
        int volume = bn.getInt("Volume");
        tv1.setText("Area: " +area);
        tv2.setText("Volume: " +volume);
        return v1;
    }
}