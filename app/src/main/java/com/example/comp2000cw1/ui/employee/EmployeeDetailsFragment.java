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
    boolean useraccount = false;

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
        LinearLayout linearLayout4 = view.findViewById(R.id.account_details);
        ImageButton toggleButton2 = view.findViewById(R.id.more2);
        ImageButton toggleButton3 = view.findViewById(R.id.more3);
        ImageButton toggleButton4 = view.findViewById(R.id.more4);


        //dropdown card 1
        toggleButton2.setOnClickListener(arg0 -> {

            if (linearLayout2.getVisibility() == View.GONE) {
                linearLayout2.setVisibility(View.VISIBLE);
                toggleButton2.setImageResource(R.drawable.baseline_arrow_upward_24);


            } else if(linearLayout2.getVisibility() == View.VISIBLE) {
                linearLayout2.setVisibility(View.GONE);
                toggleButton2.setImageResource(R.drawable.baseline_arrow_downward_24);
            }

        });

        //dropdown card 2
        toggleButton3.setOnClickListener(arg0 -> {

            if (linearLayout3.getVisibility() == View.GONE) {
                linearLayout3.setVisibility(View.VISIBLE);
                toggleButton3.setImageResource(R.drawable.baseline_arrow_upward_24);

            } else if(linearLayout3.getVisibility() == View.VISIBLE) {
                linearLayout3.setVisibility(View.GONE);
                toggleButton3.setImageResource(R.drawable.baseline_arrow_downward_24);
            }

        });

        //dropdown card 3
        toggleButton4.setOnClickListener(arg0 -> {

            if (linearLayout4.getVisibility() == View.GONE) {
                linearLayout4.setVisibility(View.VISIBLE);
                toggleButton4.setImageResource(R.drawable.baseline_arrow_upward_24);
                if(!useraccount){
                    Toast.makeText(requireContext(),
                            "No attached User account", Toast.LENGTH_SHORT).show();
                }

            } else if(linearLayout4.getVisibility() == View.VISIBLE) {
                linearLayout4.setVisibility(View.GONE);
                toggleButton4.setImageResource(R.drawable.baseline_arrow_downward_24);
            }

        });


        //Access employee data text fields
        TextInputEditText name = view.findViewById(R.id.employee_name);
        TextInputEditText email = view.findViewById(R.id.employee_email);
        TextInputEditText department = view.findViewById(R.id.employee_department);
        TextInputEditText joindate = view.findViewById(R.id.employee_joindate);
        TextView salary = view.findViewById(R.id.employee_salary);

        //Access account details text fields
        TextInputEditText username = view.findViewById(R.id.username);
        TextInputEditText password = view.findViewById(R.id.password);
        TextInputEditText role = view.findViewById(R.id.user_role);
        TextInputEditText employeeid = view.findViewById(R.id.employeeid);

        /*
        // Other info text fields
        TextInputEditText addressline1 = view.findViewById(R.id.employee_joindate);
        TextInputEditText addressline2 = view.findViewById(R.id.employee_salary);
        TextInputEditText postalcode = view.findViewById(R.id.employee_name);
        TextInputEditText phonenumber = view.findViewById(R.id.employee_email);
        TextInputEditText ecname = view.findViewById(R.id.employee_department);
        TextInputEditText ecrelation = view.findViewById(R.id.employee_joindate);
        TextInputEditText ecphonenumber = view.findViewById(R.id.employee_salary);

         */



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

                //Get attached user account
                try (UserDatabaseHelper databaseHelper = new UserDatabaseHelper(requireContext())) {
                    User user = databaseHelper.getUserByEmployeeId(employee.getId());
                    if (user != null) {
                        useraccount = true;
                        username.setHint(user.getUsername());
                        role.setHint(user.getRole());
                        password.setHint(user.getPassword());
                        String eid = String.valueOf(user.getEmployeeID());
                        employeeid.setHint(eid);

                    } else {
                        useraccount = false;
                    }
                }







                //Delete Employee Button
                Button deleteButton = view.findViewById(R.id.delete_button);
                deleteButton.setOnClickListener(v -> {

                    //Delete selected employee
                    EmployeeService.deleteEmployee(requireContext(), employee.getId());

                    //Delete user account attached to selected employee
                    try (UserDatabaseHelper databaseHelper = new UserDatabaseHelper(requireContext())) {
                        User todelete = databaseHelper.getUserByEmployeeId(id);
                        if (todelete != null){
                            boolean success = databaseHelper.deleteUser(todelete.getUsername());
                            if (success) {
                                Toast.makeText(requireContext(),
                                        "Data added", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(requireContext(),
                                        "Data not added", Toast.LENGTH_SHORT).show();
                            }
                        }

                    }
                });


                //Edit Employee Button
                Button editButton = view.findViewById(R.id.edit_button);
                editButton.setOnClickListener(v -> {

                    //Edit selected employee
                    Employee updated = new Employee();
                    //update name
                    if (!Objects.requireNonNull(name.getText()).toString().isEmpty()) {
                        String[] separated = name.getText().toString().split(" ");
                        if (separated.length > 0) updated.setFirstname(separated[0]);
                        if (separated.length > 1) updated.setLastname(separated[1]);
                    } else {
                        //don't change if field is empty
                        String[] nochange = Ename.split(" ");
                        updated.setFirstname(nochange[0]);
                        updated.setLastname(nochange[1]);
                    }

                    if (!Objects.requireNonNull(department.getText()).toString().isEmpty()) {
                        updated.setDepartment(department.getText().toString());
                    } else{
                        updated.setDepartment(Edepartment);
                    }

                    if (!Objects.requireNonNull(email.getText()).toString().isEmpty()) {
                        updated.setEmail(email.getText().toString());
                    } else{
                        updated.setEmail(Eemail);
                    }

                    if (!Objects.requireNonNull(joindate.getText()).toString().isEmpty()) {
                        updated.setJoiningdate(joindate.getText().toString());
                    } else{
                        updated.setJoiningdate(Ejoindate);
                    }

                    if (!salary.getText().toString().isEmpty()) {
                        try {
                            updated.setSalary(Float.parseFloat(salary.getText().toString()));
                        } catch (NumberFormatException e) {
                            Log.e("InputError", "Invalid salary format", e);
                        }
                    } else{
                        updated.setSalary(employee.getSalary());
                    }

                    EmployeeService.updateEmployee(requireContext(), id, updated);

                    //Delete user account attached to selected employee
                    try (UserDatabaseHelper databaseHelper = new UserDatabaseHelper(requireContext())) {
                        User todelete = databaseHelper.getUserByEmployeeId(id);
                        if (todelete != null) {
                            Toast.makeText(requireContext(),
                                    "Data added", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(requireContext(),
                                    "Data not added", Toast.LENGTH_SHORT).show();
                        }
                    }
                });


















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




    }
}