package com.example.actividad2_4;

import android.Manifest;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    MediaPlayer mediaPlayer;
    VideoView videoView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // AUDIO
        mediaPlayer = MediaPlayer.create(this, R.raw.audio);

        Button playAudioButton = findViewById(R.id.playAudioButton);
        Button pauseAudioButton = findViewById(R.id.pauseAudioButton);

        playAudioButton.setOnClickListener(v -> {
            if (!mediaPlayer.isPlaying()) {
                mediaPlayer.start();
            }
        });

        pauseAudioButton.setOnClickListener(v -> {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        });

        // VIDEO
        videoView = findViewById(R.id.myVideoView);
        Button playVideoButton = findViewById(R.id.playVideoButton);
        Button pauseVideoButton = findViewById(R.id.pauseVideoButton);

        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.video);
        videoView.setVideoURI(videoUri);

        playVideoButton.setOnClickListener(v -> videoView.start());
        pauseVideoButton.setOnClickListener(v -> videoView.pause());

        ImageView imageView = findViewById(R.id.imageView);
        Button animateButton = findViewById(R.id.animateButton);

        animateButton.setOnClickListener(v -> {
            Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
            imageView.startAnimation(fadeIn);
        });

    }
}
