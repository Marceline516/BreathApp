package com.example.mp_alternative;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FillBlankFragment extends Fragment {

    private TextView tvFillQuestion;
    private EditText etAnswer;
    private Button btnSubmit;

    private int currentIndex = 0;

    private final String[] questions = {
            "Which organ helps us breathe in and out?",
            "Which organ delivers oxygen into the blood?",
            "What is the job of red blood cells?"
    };

    private final String[][] correctAnswers = {
            {"diaphragm"},
            {"lung", "lungs"},
            {"carry oxygen", "transport oxygen", "deliver oxygen"}
    };

    public FillBlankFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_fill_blank, container, false);

        tvFillQuestion = view.findViewById(R.id.tvFillQuestion);
        etAnswer = view.findViewById(R.id.etAnswer);
        btnSubmit = view.findViewById(R.id.btnSubmit);

        setQuestion();

        btnSubmit.setOnClickListener(v -> checkAnswer());

        return view;
    }

    private void setQuestion() {
        if (currentIndex >= questions.length) {
            tvFillQuestion.setText("🎉 Great job! You’ve completed all the questions!");
            etAnswer.setVisibility(View.GONE);
            btnSubmit.setVisibility(View.GONE);
            return;
        }

        tvFillQuestion.setText(questions[currentIndex]);
        etAnswer.setText("");
    }

    private void checkAnswer() {
        String input = etAnswer.getText().toString().trim().toLowerCase();

        if (TextUtils.isEmpty(input)) {
            Toast.makeText(getContext(), "Please enter your answer!", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean isCorrect = false;
        for (String correct : correctAnswers[currentIndex]) {
            if (input.equalsIgnoreCase(correct)) {
                isCorrect = true;
                break;
            }
        }

        if (isCorrect) {
            Toast.makeText(getContext(), "✅ Correct!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(getContext(), "❌ Incorrect!", Toast.LENGTH_SHORT).show();
        }

        currentIndex++;
        setQuestion();
    }
}
