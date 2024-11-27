package com.example.comp2000cw1.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.comp2000cw1.HomescreenActivity;
import com.example.comp2000cw1.R;
import com.example.comp2000cw1.notifications.NotificationAdapter;
import com.example.comp2000cw1.notifications.NotificationEntity;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerView;
    private NotificationAdapter adapter;
    private List<NotificationEntity> notificationList;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize the notification list (you can fetch these notifications from your system)
        notificationList = new ArrayList<>();
        notificationList.add(new NotificationEntity("New Message"));
        notificationList.add(new NotificationEntity("App Update"));

        adapter = new NotificationAdapter(notificationList);
        recyclerView.setAdapter(adapter);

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


}

