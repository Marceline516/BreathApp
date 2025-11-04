package com.example.mp_alternative;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class QuizFragment extends Fragment {

    public QuizFragment() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_quiz, container, false);

        Button btnMultipleChoice = view.findViewById(R.id.btnMultipleChoice);
        Button btnFillBlank = view.findViewById(R.id.btnFillBlank);
        Button btnMatching = view.findViewById(R.id.btnMatching);

        btnMultipleChoice.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).switchToFragment(new ChoiceFragment());
            }
        });

        btnFillBlank.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).switchToFragment(new FillBlankFragment());
            }
        });

        btnMatching.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).switchToFragment(new MatchingFragment());
            }
        });

        return view;
    }
}
