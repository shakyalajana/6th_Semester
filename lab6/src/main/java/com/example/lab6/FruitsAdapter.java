package com.example.lab6;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class FruitsAdapter extends ArrayAdapter<Integer> {

    Activity context;

    public FruitsAdapter(Activity context, Integer[] image) {
        super(context, R.layout.fruits_item, image);
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View v = convertView;
        if (v == null) {
            v = context.getLayoutInflater()
                    .inflate(R.layout.fruits_item, parent, false);
        }
        ImageView iv = v.findViewById(R.id.fimg);
        iv.setImageResource(getItem(position));
        return v;
    }
}