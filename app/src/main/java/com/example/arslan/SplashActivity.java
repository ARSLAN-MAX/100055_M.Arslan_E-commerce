package com.example.arslan;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

public class SplashActivity extends AppCompatActivity {

    private ImageView splashIcon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        splashIcon = findViewById(R.id.splash_icon);

        // Pop-up animation for the main logo
        if (splashIcon != null) {
            splashIcon.setVisibility(View.VISIBLE);
            splashIcon.setAlpha(0f);
            splashIcon.setScaleX(0f);
            splashIcon.setScaleY(0f);

            splashIcon.animate()
                    .alpha(1f)
                    .scaleX(1.1f) // Scale slightly larger
                    .scaleY(1.1f)
                    .setDuration(1000)
                    .setInterpolator(new OvershootInterpolator())
                    .withEndAction(() -> {
                        // Settle back to original size
                        splashIcon.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(200)
                                .start();
                    })
                    .start();
        }

        // Transition to MainActivity
        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, MainActivity.class));
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        }, 3000);
    }
}
