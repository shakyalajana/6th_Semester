package com.example.lab6;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class GridAdapter extends ArrayAdapter<String> {
    Activity context;
    String[] name;
    int[] image;
    public GridAdapter(Activity context, String[] name, int[] image)
    {
        super(context, R.layout.custom_grid_item, name);
        this.context = context;
        this.name = name;
        this.image = image;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View v = inflater.inflate(R.layout.custom_grid_item, null, true);
        ImageView imgv = v.findViewById(R.id.img);
        TextView tv = v.findViewById(R.id.txtappname);

        imgv.setImageResource(image[position]);
        tv.setText(name[position]);

        return v;
    }
}
