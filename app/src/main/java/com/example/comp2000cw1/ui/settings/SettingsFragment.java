package com.example.comp2000cw1.ui.settings;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.comp2000cw1.LoginActivity;
import com.example.comp2000cw1.R;
import com.example.comp2000cw1.notifications.NotificationHelper;

public class SettingsFragment extends Fragment {



    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        TextView username = view.findViewById(R.id.name);
        if (LoginActivity.foundUser != null) {
            username.setText(LoginActivity.foundUser.getUsername());
        }


        return view;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        @SuppressLint("UseSwitchCompatOrMaterialCode") Switch notif = view.findViewById(R.id.switch_notifications);
        if (LoginActivity.foundUser != null) {
            if (LoginActivity.foundUser.getNotifications() == 1) {
                notif.setChecked(true);
            } else {
                notif.setChecked(false);
            }
        }


        notif.setOnCheckedChangeListener((buttonView, isChecked) -> NotificationHelper.ToggleNotifications(requireContext()));

    }
}
