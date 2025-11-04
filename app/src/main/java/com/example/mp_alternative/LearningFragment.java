package com.example.mp_alternative;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class LearningFragment extends Fragment {

    public LearningFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_learning, container, false);

        LinearLayout btnIntro = view.findViewById(R.id.btnIntro);
        LinearLayout btnOrgans = view.findViewById(R.id.btnOrgans);

        // 點 Intro ➜ IntroFragment
        btnIntro.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).switchToFragment(new IntroFragment());
            }
        });

        // 點 Organs ➜ OrgansFragment
        btnOrgans.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).switchToFragment(new OrgansFragment());
            }
        });

        return view;
    }
}
