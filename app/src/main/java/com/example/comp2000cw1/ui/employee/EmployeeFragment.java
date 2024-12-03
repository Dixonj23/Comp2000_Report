package com.example.comp2000cw1.ui.employee;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import com.example.comp2000cw1.R;
import com.example.comp2000cw1.classes.Employee;
import com.example.comp2000cw1.classes.RecyclerAdapter;
import com.example.comp2000cw1.services.EmployeeService;

import java.util.List;


public class EmployeeFragment extends Fragment {

    public static int id;
    RecyclerView.Adapter<RecyclerAdapter.ViewHolder> adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_employee, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setHasFixedSize(true); // Improves performance if size is static

        // Use a LinearLayoutManager (can be changed to GridLayoutManager, etc.)
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(requireContext());
        recyclerView.setLayoutManager(layoutManager);

        // Create a list of ItemModel objects
        EmployeeService.getAllEmployees(requireContext(), new EmployeeService.EmployeeCallback() {
            @Override
            public void onSuccess(List<Employee> employees) {
                // Handle the list of employees

                // Create the adapter and set the item click listener
                adapter = new RecyclerAdapter(employees, employee -> {
                    // Handle item click here (e.g., show a Toast, navigate, etc.)
                    Toast.makeText(getContext(), "Clicked on: " + employee.getFirstname() + " " + employee.getLastname(), Toast.LENGTH_SHORT).show();
                    id = employee.getId();
                    NavController navController = Navigation.findNavController(requireView());
                    navController.navigate(R.id.action_employee_to_employee_details);

                });

                recyclerView.setAdapter(adapter);
            }

            @Override
            public void onSuccess(Employee employee) {
                //Handle single Employee
            }
            @Override
            public void onSuccess(String message) {}
            @Override
            public void onError(String errorMessage) {}
            @Override
            public void onError(Exception error) {
                // Handle the error (e.g., show error message)
                Log.e("EmployeeError", "Error retrieving employees: " + error.getMessage());
            }
        });


        Button addButton = view.findViewById(R.id.new_button);
        NavController navController = Navigation.findNavController(requireView());

        addButton.setOnClickListener(v ->
                navController.navigate(R.id.action_employee_to_new_employee));

    }

}