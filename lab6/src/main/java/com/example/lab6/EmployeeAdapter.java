package com.example.lab6;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class EmployeeAdapter extends
        RecyclerView.Adapter<EmployeeAdapter.ViewHolder> {

    Activity context;
    String[] name, address;
    int[] eid, salary;

    public EmployeeAdapter(Activity context, int[] eid,
                           String[] name, String[] address,
                           int[] salary) {
        this.context = context;
        this.eid = eid;
        this.name = name;
        this.address = address;
        this.salary = salary;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        LayoutInflater inflater = LayoutInflater.from(context);
        View v = inflater.inflate(R.layout.employee_item,
                parent, false);

        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,
                                 int position) {

        holder.teid.setText("ID: " + eid[position]);
        holder.tname.setText("Name: " + name[position]);
        holder.tadd.setText("Address: " + address[position]);
        holder.tsal.setText("Salary: " + salary[position]);
    }

    @Override
    public int getItemCount() {
        return name.length;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView teid, tname, tadd, tsal;

        public ViewHolder(View itemView) {
            super(itemView);

            teid = itemView.findViewById(R.id.eid);
            tname = itemView.findViewById(R.id.name);
            tadd = itemView.findViewById(R.id.address);
            tsal = itemView.findViewById(R.id.salary);
        }
    }
}