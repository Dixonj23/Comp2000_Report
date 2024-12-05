package com.example.comp2000cw1.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.comp2000cw1.HomescreenActivity;
import com.example.comp2000cw1.LoginActivity;
import com.example.comp2000cw1.R;
import com.example.comp2000cw1.classes.Employee;
import com.example.comp2000cw1.notifications.NotificationAdapter;
import com.example.comp2000cw1.notifications.NotificationEntity;
import com.example.comp2000cw1.services.EmployeeService;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class HomeFragment extends Fragment {

    Button summaryButton;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize the notification list (you can fetch these notifications from your system)
        List<NotificationEntity> notificationList = new ArrayList<>();
        notificationList.add(new NotificationEntity("New Message"));
        notificationList.add(new NotificationEntity("App Update"));

        NotificationAdapter adapter = new NotificationAdapter(notificationList);
        recyclerView.setAdapter(adapter);


        TextView department = view.findViewById(R.id.department);
        TextView holiday = view.findViewById(R.id.remaining_days);

        if (LoginActivity.foundUser != null){
            EmployeeService.getEmployeeById(requireContext(), LoginActivity.foundUser.getEmployeeID(), new EmployeeService.EmployeeCallback() {
                @Override
                public void onSuccess(List<Employee> employees) {}

                @Override
                public void onSuccess(Employee employee) {

                    department.setText(employee.getDepartment());
                    String holidaydays = (employee.getLeaves() + " Days");
                    holiday.setText(holidaydays);


                }

                @Override
                public void onSuccess(String message) {}
                @Override
                public void onError(String errorMessage) {}
                @Override
                public void onError(Exception error) {}
            });
        }


        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        // Set the title in the toolbar when this fragment is visible
        if (getActivity() != null) {
            if (Objects.equals(((HomescreenActivity) getActivity()).Role.toLowerCase(), "admin")){
                ((HomescreenActivity) getActivity()).setToolbarTitle("Admin");
            }else {
                ((HomescreenActivity) getActivity()).setToolbarTitle("Employee");
            }
        }
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        summaryButton = view.findViewById(R.id.summaryButton);
        NavController navController = Navigation.findNavController(requireView());

        summaryButton.setOnClickListener(v ->
                navController.navigate(R.id.action_nav_home_to_nav_holidays));



    }


}

