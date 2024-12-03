package com.example.comp2000cw1.ui.profile;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.comp2000cw1.LoginActivity;
import com.example.comp2000cw1.R;
import com.example.comp2000cw1.classes.Employee;
import com.example.comp2000cw1.services.EmployeeService;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;
import java.util.Objects;

public class ProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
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
        TextView salary = view.findViewById(R.id.salary_amount);

        EmployeeService.getEmployeeById(requireContext(), LoginActivity.foundUser.getEmployeeID(), new EmployeeService.EmployeeCallback() {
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
                salary.setText(Esalary);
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
