package com.example.comp2000cw1.ui.employee;

import android.icu.util.Calendar;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.comp2000cw1.R;
import com.example.comp2000cw1.classes.Employee;
import com.example.comp2000cw1.services.EmployeeService;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Date;
import java.util.Objects;


public class NewEmployeeFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_new_employee, container, false);
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        Button cancelButton = view.findViewById(R.id.cancel_button);
        NavController navController = Navigation.findNavController(requireView());

        cancelButton.setOnClickListener(v ->
                navController.navigate(R.id.action_new_employee_to_employee));

        Button submitButton = view.findViewById(R.id.create_button);
        TextInputEditText name = view.findViewById(R.id.employee_name);
        TextInputEditText email = view.findViewById(R.id.employee_email);
        TextInputEditText department = view.findViewById(R.id.employee_department);
        TextInputEditText joiningdate = view.findViewById(R.id.employee_joindate);
        TextInputEditText id = view.findViewById(R.id.employee_id);
        submitButton.setOnClickListener(v -> {

            //Add New Employee
            String[] separated = (Objects.requireNonNull(name.getText())).toString().split(" ");
            Date currentTime = Calendar.getInstance().getTime();
            String joindate;
            if (Objects.requireNonNull(joiningdate.getText()).toString().isEmpty()){
                joindate = String.valueOf(currentTime);
            } else{
                joindate = Objects.requireNonNull(joiningdate.getText()).toString();
            }

            int salary = 1000;


            /*
            Employee employee = new Employee(
                    separated[0],
                    separated[1],
                    Objects.requireNonNull(email.getText()).toString(),
                    Objects.requireNonNull(department.getText()).toString(),
                    salary,
                    joindate
                    );

             */

            Employee employee = new Employee(250,"test", "testington", "test@test", "testing", 1000, String.valueOf(currentTime));
            EmployeeService.addEmployee(requireContext(),employee);















            /*
            User data = new User(
                    Objects.requireNonNull(name.getText()).toString(),
                    Integer.parseInt(editTextAge.getText().toString()),
                    editTextEmail.getText().toString());
            UserDatabaseHelper databaseHelper = new UserDatabaseHelper(requireContext());
            boolean success = databaseHelper.adduser(data);
            if (success){
                Toast.makeText(MainActivity.this,
                        "Data added", Toast.LENGTH_SHORT).show();
            }else {
                Toast.makeText(MainActivity.this,
                        "Data not added", Toast.LENGTH_SHORT).show();
            }

             */
        });
    }
}