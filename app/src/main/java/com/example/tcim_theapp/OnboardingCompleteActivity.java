package com.example.tcim_theapp;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;


import androidx.appcompat.app.AppCompatActivity;


public class OnboardingCompleteActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_onboarding_complete);

        ImageView check = findViewById(R.id.checkMark);
        check.setScaleX(0f); check.setScaleY(0f);
        check.animate().scaleX(1f).scaleY(1f).setDuration(500).setStartDelay(200).start();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(this, HomeActivity.class));
            finish();
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        }, 2000);
    }
}
