package com.example.comp2000cw1.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.comp2000cw1.HomescreenActivity;
import com.example.comp2000cw1.R;


import java.util.Objects;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.fragment_home, container, false);

        return rootView;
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

