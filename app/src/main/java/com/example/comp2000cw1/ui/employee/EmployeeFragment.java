package com.example.comp2000cw1.ui.employee;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.comp2000cw1.R;
import com.example.comp2000cw1.classes.Employee;
import com.example.comp2000cw1.classes.RecyclerAdapter;

import java.util.ArrayList;
import java.util.List;


public class EmployeeFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_employee, container, false);

        // Initialize RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setHasFixedSize(true); // Improves performance if size is static

        // Use a LinearLayoutManager (can be changed to GridLayoutManager, etc.)
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(requireContext());
        recyclerView.setLayoutManager(layoutManager);

        // Create a list of ItemModel objects
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee(1, "John Doe", "Lecturer", "Computing"));
        employeeList.add(new Employee(2, "Jane Doe", "Lecturer", "Computing"));
        employeeList.add(new Employee(3, "John Smith", "Lecturer", "Computing"));



        RecyclerView.Adapter<RecyclerAdapter.ViewHolder> adapter = new RecyclerAdapter(employeeList);
        recyclerView.setAdapter(adapter);

        return view;
    }

}