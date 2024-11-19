package com.example.comp2000cw1.ui.employee;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp2000cw1.R;

import java.util.List;

public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.ViewHolder> {

    private List<Employee> employeeList;

    // Constructor
    public RecyclerAdapter(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }

    // ViewHolder class holds the views for each item
    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView imageView;
        public TextView nametextView;
        public TextView jobtitleTextView;
        public TextView departmenttextView;

        public ViewHolder(View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.item_image);
            nametextView = itemView.findViewById(R.id.item_name);
            jobtitleTextView = itemView.findViewById(R.id.item_jobtitle);
            departmenttextView = itemView.findViewById(R.id.item_department);

        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate item layout
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.recycler_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Employee currentItem = employeeList.get(position);
        holder.nametextView.setText(currentItem.getName());
        holder.jobtitleTextView.setText(currentItem.getJobtitle());
        holder.departmenttextView.setText(currentItem.getDepartment());
    }

    @Override
    public int getItemCount() {
        return employeeList.size();
    }
}
