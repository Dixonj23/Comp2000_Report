package com.example.comp2000cw1.ui.employee;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.comp2000cw1.R;
import com.example.comp2000cw1.classes.Employee;
import com.example.comp2000cw1.services.EmployeeService;
import com.example.comp2000cw1.users.User;
import com.example.comp2000cw1.users.UserDatabaseHelper;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;
import java.util.Objects;


public class EmployeeDetailsFragment extends Fragment {
    int id = EmployeeFragment.id;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        return inflater.inflate(R.layout.fragment_employee_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Access the LinearLayout and Button
        LinearLayout linearLayout2 = view.findViewById(R.id.address_details);
        LinearLayout linearLayout3 = view.findViewById(R.id.emergency_details);
        ImageButton toggleButton2 = view.findViewById(R.id.more2);
        ImageButton toggleButton3 = view.findViewById(R.id.more3);



        toggleButton2.setOnClickListener(arg0 -> {

            if (linearLayout2.getVisibility() == View.GONE) {
                linearLayout2.setVisibility(View.VISIBLE);
                toggleButton2.setImageResource(R.drawable.baseline_arrow_upward_24);


            } else if(linearLayout2.getVisibility() == View.VISIBLE) {
                linearLayout2.setVisibility(View.GONE);
                toggleButton2.setImageResource(R.drawable.baseline_arrow_downward_24);
            }

        });

        toggleButton3.setOnClickListener(arg0 -> {

            if (linearLayout3.getVisibility() == View.GONE) {
                linearLayout3.setVisibility(View.VISIBLE);
                toggleButton3.setImageResource(R.drawable.baseline_arrow_upward_24);

            } else if(linearLayout3.getVisibility() == View.VISIBLE) {
                linearLayout3.setVisibility(View.GONE);
                toggleButton3.setImageResource(R.drawable.baseline_arrow_downward_24);
            }

        });


        //Access employee data text fields
        TextInputEditText name = view.findViewById(R.id.employee_name);
        TextInputEditText email = view.findViewById(R.id.employee_email);
        TextInputEditText department = view.findViewById(R.id.employee_department);
        TextInputEditText joindate = view.findViewById(R.id.employee_joindate);
        TextView salary = view.findViewById(R.id.employee_salary);



        EmployeeService.getEmployeeById(requireContext(), id, new EmployeeService.EmployeeCallback() {
            @Override
            public void onSuccess(List<Employee> employees) {
                // Handle list of employees (if applicable)
            }
            @Override
            public void onSuccess(Employee employee) {
                String Ename = employee.getFirstname() + " " + employee.getLastname();
                String Eemail = employee.getEmail();
                String Edepartment = employee.getDepartment();
                String Ejoindate = employee.getJoiningdate();
                String Esalary = "£ " + employee.getSalary();

                //Display employee data
                name.setHint(Ename);
                email.setHint(Eemail);
                department.setHint(Edepartment);
                joindate.setHint(Ejoindate);
                salary.setHint(Esalary);
            }
            @Override
            public void onSuccess(String message) {}
            @Override
            public void onError(String errorMessage) {}
            @Override
            public void onError(Exception error) {
                Log.e("EmployeeError", Objects.requireNonNull(error.getMessage()));
            }
        });




        //Delete Employee Button
        Button deleteButton = view.findViewById(R.id.delete_button);
        deleteButton.setOnClickListener(v -> {

            //Delete selected employee
            EmployeeService.deleteEmployee(requireContext(), id);

            //Delete user account attached to selected employee
            try (UserDatabaseHelper databaseHelper = new UserDatabaseHelper(requireContext())) {
                User todelete = databaseHelper.getUserByEmployeeId(id);
                boolean success = databaseHelper.deleteUser(todelete.getUsername());
                if (success) {
                    Toast.makeText(requireContext(),
                            "Data added", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(requireContext(),
                            "Data not added", Toast.LENGTH_SHORT).show();
                }
            }
        });


    }
}