package com.example.comp2000cw1.ui.settings;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.comp2000cw1.R;
import com.example.comp2000cw1.notifications.NotificationHelper;

public class SettingsFragment extends Fragment {



    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_settings, container, false);
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        @SuppressLint("UseSwitchCompatOrMaterialCode") Switch notif = view.findViewById(R.id.switch_notifications);

        notif.setChecked(NotificationHelper.getState(requireContext()));


        notif.setOnCheckedChangeListener((buttonView, isChecked) -> NotificationHelper.ToggleNotifications());

    }
}
