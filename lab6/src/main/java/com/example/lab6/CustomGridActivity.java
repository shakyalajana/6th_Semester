package com.example.lab6;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CustomGridActivity extends AppCompatActivity {

    GridView gd;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_custom_grid);
        gd = findViewById(R.id.customgrid);
        String[] appname = {"Youtube", "Instagram", "WhatsApp", "Snapchat"};
        int[] image = {R.drawable.youtube, R.drawable.insta, R.drawable.whatsapp, R.drawable.snap};

        GridAdapter adapter = new GridAdapter(this, appname, image);
        gd.setAdapter(adapter);

        gd.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                if(i==0)
                {
                    Intent in = new Intent(Intent.ACTION_VIEW);
                    in.setData(Uri.parse("https://www.youtube.com/"));
                    startActivity(in);
                }
                if(i==1)
                {
                    Intent in = new Intent(Intent.ACTION_VIEW);
                    in.setData(Uri.parse("https://www.instagram.com"));
                    startActivity(in);
                }
                if(i==2)
                {
                    Intent in = new Intent(Intent.ACTION_VIEW);
                    in.setData(Uri.parse("https://www.whatsapp.com"));
                    startActivity(in);
                }
                if(i==3)
                {
                    Intent in = new Intent(Intent.ACTION_VIEW);
                    in.setData(Uri.parse("https://www.snapchat.com"));
                    startActivity(in);
                }
            }
        });
    }
}