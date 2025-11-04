package com.example.mp_alternative;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottomNavigationView);

        // 初始載入 HomeFragment
        if (savedInstanceState == null) {
            switchToFragment(new HomeFragment());
        }

        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selected = null;

            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                selected = new HomeFragment();
            } else if (itemId == R.id.nav_learning) {
                selected = new LearningFragment();
            } else if (itemId == R.id.nav_quiz) {
                selected = new QuizFragment();
            }else if (itemId == R.id.nav_opencv) {
                selected = new OpenCVFragment(); // ❗我們稍後來實作它
            }

            if (selected != null) {
                switchToFragment(selected);
                return true;
            }
            return false;
        });
    }

    // 外部 Fragment 呼叫切換時使用
    public void switchToFragment(@NonNull Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
