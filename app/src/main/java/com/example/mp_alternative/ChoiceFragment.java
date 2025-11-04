package com.example.mp_alternative;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ChoiceFragment extends Fragment {

    private TextView tvQuestion;
    private Button btnA, btnB, btnC, btnD;

    private int currentQuestion = 0;

    private final String[] questions = {
            "What is the function of the lungs?",
            "What is the role of the nose in breathing?",
            "What does the windpipe do?"
    };


    private final String[][] options = {
            {"Eat food", "Deliver oxygen to the blood", "Control heartbeat", "Produce sound"},
            {"Drain water", "Inhale air", "Transmit nerves", "Digest food"},
            {"Help with bowel movement", "Carry air to the lungs", "Receive sound", "Filter blood"}
    };


    private final int[] correctAnswers = {1, 1, 1};

    public ChoiceFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_choice, container, false);

        tvQuestion = view.findViewById(R.id.tvQuestion);
        btnA = view.findViewById(R.id.btnA);
        btnB = view.findViewById(R.id.btnB);
        btnC = view.findViewById(R.id.btnC);
        btnD = view.findViewById(R.id.btnD);

        setQuestion();

        View.OnClickListener answerListener = v -> {
            int selected = -1;
            if (v == btnA) selected = 0;
            else if (v == btnB) selected = 1;
            else if (v == btnC) selected = 2;
            else if (v == btnD) selected = 3;

            checkAnswer(selected);
        };

        btnA.setOnClickListener(answerListener);
        btnB.setOnClickListener(answerListener);
        btnC.setOnClickListener(answerListener);
        btnD.setOnClickListener(answerListener);

        return view;
    }

    private void setQuestion() {
        if (currentQuestion >= questions.length) {
            tvQuestion.setText("🎉 Congratulations on completing all the multiple-choice questions！");
            btnA.setVisibility(View.GONE);
            btnB.setVisibility(View.GONE);
            btnC.setVisibility(View.GONE);
            btnD.setVisibility(View.GONE);
            return;
        }

        tvQuestion.setText(questions[currentQuestion]);
        btnA.setText("A. " + options[currentQuestion][0]);
        btnB.setText("B. " + options[currentQuestion][1]);
        btnC.setText("C. " + options[currentQuestion][2]);
        btnD.setText("D. " + options[currentQuestion][3]);
    }

    private void checkAnswer(int selected) {
        if (selected == correctAnswers[currentQuestion]) {
            Toast.makeText(getContext(), "✅ Correct！", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(getContext(), "❌ Incorrect！", Toast.LENGTH_SHORT).show();
        }

        currentQuestion++;
        setQuestion();
    }
}
