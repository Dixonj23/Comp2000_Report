package com.example.comp2000cw1.classes;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp2000cw1.R;

import java.util.List;

public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.ViewHolder> {

    private final List<Employee> employeeList;
    private final OnItemClickListener onItemClickListener;

    // Constructor
    public RecyclerAdapter(List<Employee> employeeList, OnItemClickListener onItemClickListener) {
        this.employeeList = employeeList;
        this.onItemClickListener = onItemClickListener;
    }

    // ViewHolder class holds the views for each item
    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView imageView;
        public TextView nametextView;
        public TextView emailTextView;
        public TextView departmenttextView;
        CardView cardView;

        public ViewHolder(View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.item_image);
            nametextView = itemView.findViewById(R.id.item_name);
            emailTextView = itemView.findViewById(R.id.item_email);
            departmenttextView = itemView.findViewById(R.id.item_department);
            cardView = itemView.findViewById(R.id.card_button); // Assuming CardView is in item_employee layout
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

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Employee currentItem = employeeList.get(position);
        // Set up the employee data on the views
        holder.nametextView.setText(currentItem.getFirstname() + " " + currentItem.getLastname());
        holder.emailTextView.setText(currentItem.getEmail());
        holder.departmenttextView.setText(currentItem.getDepartment());


        // Set the click listener for the CardView in each item
        holder.cardView.setOnClickListener(view -> {
            // Pass the employee object to the listener
            onItemClickListener.onItemClick(currentItem);
        });

    }

    @Override
    public int getItemCount() {
        return employeeList.size();
    }

    // ViewHolder for the RecyclerView

    // Interface for item click handling
    public interface OnItemClickListener {
        void onItemClick(Employee employee);
    }
}
