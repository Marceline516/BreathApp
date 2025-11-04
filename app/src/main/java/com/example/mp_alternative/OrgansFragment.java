package com.example.mp_alternative;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class OrgansFragment extends Fragment {

    public OrgansFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_organs, container, false);

        ViewPager2 viewPager = view.findViewById(R.id.viewPager);

        int[] imageRes = {
                R.drawable.nose_mouth,
                R.drawable.trachea,
                R.drawable.lungs,
                R.drawable.blood,
                R.drawable.diaphragm,
                R.drawable.exhale
        };

        String[] texts = {
                "Air enters through the nose, like opening a door to let oxygen into the house.",
                "Oxygen hops on the windpipe train, getting ready to travel deep into the body.",
                "The lungs act like filters, handing the oxygen over to red blood cells.",
                "Red blood cells are like delivery workers, carrying oxygen to every corner of the body.",
                "They also help us breathe in and out, just like balloons inflating and deflating.",
                "The used gas (CO₂) is then released from the body."
        };

        OrganAdapter adapter = new OrganAdapter(requireContext(), imageRes, texts);
        viewPager.setAdapter(adapter);

        return view;
    }
}
