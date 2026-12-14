package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/** Tab 1: the module cards (grid) from Assignment 2. */
public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView tvWelcome = view.findViewById(R.id.tvWelcome);
        tvWelcome.setText("Welcome, " + new SessionManager(requireContext()).getName() + "!");

        View.OnClickListener listener = v -> {
            String module = String.valueOf(v.getTag());
            DashboardActivity activity = (DashboardActivity) requireActivity();
            switch (module) {
                case "Courses":
                    activity.selectTab(1);
                    break;
                case "Schedule":
                    activity.selectTab(2);
                    break;
                case "Profile":
                    startActivity(new Intent(requireContext(), ProfileActivity.class));
                    break;
                default:
                    Toast.makeText(requireContext(), module + " module clicked",
                            Toast.LENGTH_SHORT).show();
            }
        };

        int[] cardIds = {R.id.cardCourses, R.id.cardSchedule, R.id.cardAttendance,
                R.id.cardMessages, R.id.cardSettings, R.id.cardProfile};
        for (int id : cardIds) {
            view.findViewById(id).setOnClickListener(listener);
        }
    }
}
