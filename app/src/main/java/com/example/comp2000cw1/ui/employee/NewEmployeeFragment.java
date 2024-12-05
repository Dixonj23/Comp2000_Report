package com.example.comp2000cw1.ui.employee;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import com.example.comp2000cw1.R;
import com.example.comp2000cw1.classes.Employee;
import com.example.comp2000cw1.services.EmployeeService;
import com.example.comp2000cw1.users.User;
import com.example.comp2000cw1.users.UserDatabaseHelper;
import com.google.android.material.textfield.TextInputEditText;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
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

        //Get employee data
        TextInputEditText name = view.findViewById(R.id.employee_name);
        TextInputEditText email = view.findViewById(R.id.employee_email);
        TextInputEditText department = view.findViewById(R.id.employee_department);
        TextInputEditText joiningdate = view.findViewById(R.id.employee_joindate);

        //Add New Employee
        Button submitButton = view.findViewById(R.id.create_button);
        submitButton.setOnClickListener(v -> {

            //Get name in two parts (first and last)
            String[] separated = (Objects.requireNonNull(name.getText())).toString().split(" ");


           //Get joining date, either current time or set date

            // Get the current date
            LocalDate currentDate = LocalDate.now();

            // Format the date to yyyy-MM-dd
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String formattedDate = currentDate.format(formatter);
            String joindate;
            if (Objects.requireNonNull(joiningdate.getText()).toString().isEmpty()){
                joindate = String.valueOf(formattedDate);
            } else{
                joindate = Objects.requireNonNull(joiningdate.getText()).toString();
            }

            //Get salary
            String salary = "1000.00";


            Employee newemployee = new Employee();
            newemployee.setFirstname( separated[0]);
            newemployee.setLastname(separated[1]);
            newemployee.setDepartment(Objects.requireNonNull(department.getText()).toString());
            newemployee.setEmail(Objects.requireNonNull(email.getText()).toString());
            newemployee.setJoiningdate(joindate);
            newemployee.setSalary(Float.parseFloat(salary));

            //Add employee and use callback to add User with correct user ID
            EmployeeService.addEmployee(requireContext(), newemployee, new EmployeeService.EmployeeCallback() {
                @Override
                public void onSuccess(List<Employee> employees) {}
                @Override
                public void onSuccess(Employee employee) {
                    Log.d("Test", "Employee id = " + employee.getId());
                }
                @Override
                public void onSuccess(String message) {}
                @Override
                public void onError(String errorMessage) {
                    Toast.makeText(requireContext(), "Failed to add Employee: " + errorMessage, Toast.LENGTH_SHORT).show();
                }
                @Override
                public void onError(Exception error) {}
            });




            //get user data
            TextInputEditText username = view.findViewById(R.id.username);
            TextInputEditText password = view.findViewById(R.id.password);
            TextInputEditText role = view.findViewById(R.id.role);


            EmployeeService.getAllEmployees(requireContext(), new EmployeeService.EmployeeCallback(){

                @Override
                public void onSuccess(List<Employee> employees) {
                    for (Employee employee : employees) {
                        //If employee is found
                        if (employee.getEmail().equals(Objects.requireNonNull(email.getText()).toString())) {
                            Log.d("Test", "Employee id = " + employee.getId());

                            //Create attached user account using default values
                            User data = new User(
                                    Objects.requireNonNull(username.getText()).toString(),
                                    Objects.requireNonNull(password.getText()).toString(),
                                    Objects.requireNonNull(role.getText()).toString(),
                                    1,
                                    employee.getId()
                            );
                            try (UserDatabaseHelper databaseHelper = new UserDatabaseHelper(requireContext())) {
                                boolean success = databaseHelper.adduser(data);
                                if (success) {
                                    Toast.makeText(requireContext(),
                                            "Data added", Toast.LENGTH_SHORT).show();
                                    Log.d("Test", "New Employee id = " + data.getEmployeeID());
                                } else {
                                    Toast.makeText(requireContext(),
                                            "Data not added", Toast.LENGTH_SHORT).show();
                                }
                            }
                        }
                        else {
                            Log.d("Test", "Employee not found");
                        }
                    }

                }

                @Override
                public void onSuccess(Employee employee) {}
                @Override
                public void onSuccess(String message) {}
                @Override
                public void onError(String errorMessage) {}
                @Override
                public void onError(Exception error) {}
            });

        });
    }
}