package com.example.assignment2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/** Tab 3: ListView + default ArrayAdapter fed from a string-array (internal data). */
public class ScheduleFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_schedule, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ListView listView = view.findViewById(R.id.lvSchedule);
        String[] items = getResources().getStringArray(R.array.schedule_items);

        // Default adapter: ArrayAdapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(), R.layout.item_schedule, R.id.tvSchedule, items);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, v, position, id) ->
                Toast.makeText(requireContext(), items[position], Toast.LENGTH_SHORT).show());
    }
}
