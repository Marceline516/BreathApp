package com.example.mp_alternative;

import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;

public class IntroFragment extends Fragment {

    private TextView typingText;
    private ImageView slideImage;
    private Handler handler = new Handler();
    private int charIndex = 0;
    private int messageIndex = 0;
    private MediaPlayer mediaPlayer;

    private final String[] messages = {
            "Do you know why we need to breathe?",
            "Because our bodies need energy!",
            "And that energy comes from the oxygen we breathe in.",
            "Just like a car needs fuel to get moving!"
    };

    private final int[] slideImages = {
            R.drawable.breathe,    //  messages[0]
            R.drawable.energy,     //  messages[1]
            R.drawable.oxygen,     // messages[2]
            R.drawable.car         // messages[3]
    };

    public IntroFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_intro, container, false);

        typingText = view.findViewById(R.id.typingText);
        slideImage = view.findViewById(R.id.slideImage);

        // volume max
        AudioManager audioManager = (AudioManager) requireActivity().getSystemService(getContext().AUDIO_SERVICE);
        if (audioManager != null) {
            int maxVolume = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC);
            audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, maxVolume, 0);
        }

        // play
        mediaPlayer = MediaPlayer.create(getContext(), R.raw.intro_voice);
        mediaPlayer.start();

        // text animation
        showNextMessage();

        return view;
    }

    private void showNextMessage() {
        if (messageIndex >= messages.length) return;

        String msg = messages[messageIndex];
        typingText.setText("");
        charIndex = 0;

        Glide.with(this)
                .load(slideImages[messageIndex])
                .into(slideImage);

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (charIndex <= msg.length()) {
                    typingText.setText(msg.substring(0, charIndex));
                    charIndex++;
                    handler.postDelayed(this, 60);
                } else {
                    messageIndex++;
                    handler.postDelayed(() -> showNextMessage(), 1000);
                }
            }
        }, 60);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
    }
}
