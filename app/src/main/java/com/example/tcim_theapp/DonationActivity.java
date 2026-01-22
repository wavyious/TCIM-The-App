package com.example.tcim_theapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class DonationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donation);

        CardView offlineCard = findViewById(R.id.offlineModeCard);

        CardView onlineCard = findViewById(R.id.onlineModeCard);

        offlineCard.setOnClickListener(v -> {
            animateCard(offlineCard);
            startActivity(new Intent(this, OfflineActivity.class));
        });

        onlineCard.setOnClickListener(v -> {
            animateCard(onlineCard);
            startActivity(new Intent(this, OnlineActivity.class));
        });
    }
    private void animateCard(CardView card) {
        card.animate().scaleX(0.97f).scaleY(0.97f).setDuration(100).withEndAction(() -> {
            card.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
        }).start();
    }

}