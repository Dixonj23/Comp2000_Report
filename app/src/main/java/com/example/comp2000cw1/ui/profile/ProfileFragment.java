package com.example.comp2000cw1.ui.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.comp2000cw1.HomescreenActivity;
import com.example.comp2000cw1.R;

public class ProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onResume() {
        super.onResume();
        // Set the title in the toolbar when this fragment is visible
        if (getActivity() != null) {
            ((HomescreenActivity) getActivity()).setToolbarTitle("Profile");
        }
    }



    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Access the LinearLayout and Button
        LinearLayout linearLayout = view.findViewById(R.id.contact_details);
        LinearLayout linearLayout2 = view.findViewById(R.id.address_details);
        LinearLayout linearLayout3 = view.findViewById(R.id.emergency_details);
        ImageButton toggleButton = view.findViewById(R.id.more1);
        ImageButton toggleButton2 = view.findViewById(R.id.more2);
        ImageButton toggleButton3 = view.findViewById(R.id.more3);


        toggleButton.setOnClickListener(arg0 -> {

            if (linearLayout.getVisibility() == View.VISIBLE) {
                linearLayout.setVisibility(View.GONE);
                toggleButton.setImageResource(R.drawable.baseline_arrow_upward_24);

            } else {
                linearLayout.setVisibility(View.VISIBLE);
                toggleButton.setImageResource(R.drawable.baseline_arrow_downward_24);
            }

        });

        toggleButton2.setOnClickListener(arg0 -> {

            if (linearLayout2.getVisibility() == View.VISIBLE) {
                linearLayout2.setVisibility(View.GONE);
                toggleButton2.setImageResource(R.drawable.baseline_arrow_upward_24);

            } else {
                linearLayout2.setVisibility(View.VISIBLE);
                toggleButton2.setImageResource(R.drawable.baseline_arrow_downward_24);
            }

        });

        toggleButton3.setOnClickListener(arg0 -> {

            if (linearLayout3.getVisibility() == View.VISIBLE) {
                linearLayout3.setVisibility(View.GONE);
                toggleButton3.setImageResource(R.drawable.baseline_arrow_upward_24);

            } else {
                linearLayout3.setVisibility(View.VISIBLE);
                toggleButton3.setImageResource(R.drawable.baseline_arrow_downward_24);
            }

        });





    }


}
