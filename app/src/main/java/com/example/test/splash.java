package com.example.test;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class splash extends AppCompatActivity {

    private static final int SPLASH_TIMEOUT = 3000; // 5 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash);

        // Load the fade-in animation
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Apply the animation to the ImageView (or TextView)
        ImageView logo = findViewById(R.id.SplIcon);  // Replace with your ImageView ID
        TextView appName = findViewById(R.id.app_name); // Replace with your TextView ID
        logo.startAnimation(fadeIn);
        appName.startAnimation(fadeIn);

        // Delay to transition to MainActivity
        new Handler().postDelayed(() -> {

            Intent intent = new Intent(splash.this, MainActivity.class);
            startActivity(intent);
            finish(); // Close SplashActivity so it won't show when back button is pressed
        }, SPLASH_TIMEOUT);
    }
}
