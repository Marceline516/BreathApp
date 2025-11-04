package com.example.mp_alternative;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MatchingFragment extends Fragment {

    private ListView listOrgans, listFunctions;

    private final String[] organs = {"Nose", "Windpipe", "Lungs", "Diaphragm", "Blood"};
    private final String[] functions = {
            "Pathway for air to the lungs",
            "Entry point for air",
            "Helps inhale and exhale",
            "Delivers oxygen to blood",
            "Carries oxygen through body"
    };

    // Organ to Function
    private final Map<String, String> correctMatches = new HashMap<String, String>() {{
        put("Nose", "Entry point for air");
        put("Windpipe", "Pathway for air to the lungs");
        put("Lungs", "Delivers oxygen to blood");
        put("Diaphragm", "Helps inhale and exhale");
        put("Blood", "Carries oxygen through body");
    }};

    private String selectedOrgan = null;
    private Set<String> matchedOrgans = new HashSet<>();

    public MatchingFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_matching, container, false);

        listOrgans = view.findViewById(R.id.listOrgans);
        listFunctions = view.findViewById(R.id.listFunctions);

        ArrayAdapter<String> organsAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_list_item_1, organs);
        listOrgans.setAdapter(organsAdapter);

        ArrayAdapter<String> functionsAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_list_item_1, functions);
        listFunctions.setAdapter(functionsAdapter);

        listOrgans.setOnItemClickListener((parent, view1, position, id) -> {
            selectedOrgan = organs[position];
            Toast.makeText(getContext(), "Selected: " + selectedOrgan, Toast.LENGTH_SHORT).show();
        });

        listFunctions.setOnItemClickListener((parent, view12, position, id) -> {
            if (selectedOrgan == null) {
                Toast.makeText(getContext(), "Please select an organ first", Toast.LENGTH_SHORT).show();
                return;
            }

            String selectedFunction = functions[position];
            String correct = correctMatches.get(selectedOrgan);

            if (matchedOrgans.contains(selectedOrgan)) {
                Toast.makeText(getContext(), "Already matched", Toast.LENGTH_SHORT).show();
            } else if (correct.equals(selectedFunction)) {
                Toast.makeText(getContext(), "✅ Correct Match!", Toast.LENGTH_SHORT).show();
                matchedOrgans.add(selectedOrgan);
            } else {
                Toast.makeText(getContext(), "❌ Wrong Match", Toast.LENGTH_SHORT).show();
            }

            selectedOrgan = null;

            if (matchedOrgans.size() == organs.length) {
                Toast.makeText(getContext(), "🎉 All matches complete!", Toast.LENGTH_LONG).show();
            }
        });

        return view;
    }
}
