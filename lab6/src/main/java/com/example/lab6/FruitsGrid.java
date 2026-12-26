package com.example.lab6;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class FruitsGrid extends AppCompatActivity {

    GridView gd;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fruits_grid);
        gd = findViewById(R.id.fgrid);

        String[] name = {"Apple", "Banana", "Peach", "Persimmon", "Jackfruit", "Orange", "Avocado", "Tangerine", "Grapes", "Mango"};
        Integer[] images = {R.drawable.ic_launcher_background, R.drawable.ic_launcher_background, R.drawable.ic_launcher_background,
                R.drawable.snap, R.drawable.insta, R.drawable.ic_launcher_background,
                R.drawable.ic_launcher_background, R.drawable.ic_launcher_background, R.drawable.ic_launcher_background,
                R.drawable.ic_launcher_background};


        FruitsAdapter adapter = new FruitsAdapter(this, images);
        gd.setAdapter(adapter);
        gd.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Toast.makeText(FruitsGrid.this, name[i]+" is clicked", Toast.LENGTH_SHORT).show();
            }
        });

    }
}