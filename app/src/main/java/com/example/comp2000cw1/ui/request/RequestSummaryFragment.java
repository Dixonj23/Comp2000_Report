package com.example.comp2000cw1.ui.request;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.comp2000cw1.HomescreenActivity;
import com.example.comp2000cw1.R;


public class RequestSummaryFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_request_summary, container, false);
    }

    @Override
    public void onResume() {
        super.onResume();
        // Set the title in the toolbar when this fragment is visible
        if (getActivity() != null) {
            ((HomescreenActivity) getActivity()).setToolbarTitle("Request Summary");
        }
    }
}