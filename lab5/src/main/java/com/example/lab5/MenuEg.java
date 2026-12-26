package com.example.lab5;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenuEg extends AppCompatActivity {

    LinearLayout layout;
    Button b1, b2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_eg);
        Toolbar t = findViewById(R.id.optionbar);
        setSupportActionBar(t);

        layout = findViewById(R.id.main);
        b1 = findViewById(R.id.con);
        registerForContextMenu(b1);

        //For POPUP Menu
        b2 = findViewById(R.id.pop);
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                android.widget.PopupMenu pm = new android.widget.PopupMenu(MenuEg.this, b2);
                pm.inflate(R.menu.popupmenu);
                pm.show();
                pm.setOnMenuItemClickListener(new android.widget.PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem menuItem) {
                        int id = menuItem.getItemId();

                        if(id == R.id.copy)
                        {
                            Toast.makeText(MenuEg.this, "Copy item is clicked", Toast.LENGTH_SHORT).show();
                        }
                        if(id == R.id.paste)
                        {
                            Toast.makeText(MenuEg.this, "Paste item is clicked", Toast.LENGTH_SHORT).show();
                        }
                        if(id == R.id.select)
                        {
                            Toast.makeText(MenuEg.this, "Select item is clicked", Toast.LENGTH_SHORT).show();
                        }
                        if(id == R.id.print)
                        {
                            Toast.makeText(MenuEg.this, "Print item is clicked", Toast.LENGTH_SHORT).show();
                        }

                        return true;
                    }
                });
            }
        });
    }


    //For Otion Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.optionmenu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if(R.id.home == id)
        {
            Toast.makeText(this, "Home Item is clicked", Toast.LENGTH_LONG).show();
        }

        if(R.id.about == id)
        {
            Toast.makeText(this, "About Item is clicked", Toast.LENGTH_LONG).show();
        }

        if(R.id.download == id)
        {
            Toast.makeText(this, "Download Item is clicked", Toast.LENGTH_LONG).show();
        }

        if(R.id.exit == id)
        {
            Toast.makeText(this, "Exit Item is clicked", Toast.LENGTH_LONG).show();
        }
        return true;
    }

    //For Context Menu
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.contextmenu, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if(id == R.id.red)
        {
            layout.setBackgroundColor(Color.RED);
        }
        if(id == R.id.green)
        {
            layout.setBackgroundColor(Color.GREEN);
        }
        if(id == R.id.blue)
        {
            layout.setBackgroundColor(Color.BLUE);
        }
        if(id == R.id.black)
        {
            layout.setBackgroundColor(Color.BLACK);
        }
        return true;
    }
}