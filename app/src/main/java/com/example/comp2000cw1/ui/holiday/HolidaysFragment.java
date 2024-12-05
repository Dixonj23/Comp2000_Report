package com.example.comp2000cw1.ui.holiday;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.comp2000cw1.HomescreenActivity;
import com.example.comp2000cw1.LoginActivity;
import com.example.comp2000cw1.R;
import com.example.comp2000cw1.classes.Employee;
import com.example.comp2000cw1.services.EmployeeService;

import java.util.List;

public class HolidaysFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_holidays, container, false);

        TextView holiday = view.findViewById(R.id.remaining_days);

        if (LoginActivity.foundUser != null) {
            EmployeeService.getEmployeeById(requireContext(), LoginActivity.foundUser.getEmployeeID(), new EmployeeService.EmployeeCallback() {
                @Override
                public void onSuccess(List<Employee> employees) {
                }

                @Override
                public void onSuccess(Employee employee) {

                    String holidaydays = (employee.getLeaves() + " Days");
                    holiday.setText(holidaydays);


                }

                @Override
                public void onSuccess(String message) {
                }

                @Override
                public void onError(String errorMessage) {
                }

                @Override
                public void onError(Exception error) {
                }
            });
        }



        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        // Set the title in the toolbar when this fragment is visible
        if (getActivity() != null) {
            ((HomescreenActivity) getActivity()).setToolbarTitle("Holidays");
        }
    }
}

