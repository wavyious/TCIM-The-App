package com.example.tcim_theapp;


import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class OnlineActivity extends AppCompatActivity {

    ImageView d17Card;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_online);

        d17Card = findViewById(R.id.d17Card);

        d17Card.setOnClickListener(v -> {
            Intent launchIntent = getPackageManager().getLaunchIntentForPackage("tn.poste.d17");
            if (launchIntent != null) {
                startActivity(launchIntent);
            } else {
                Intent fallback = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.d17.tn"));
                startActivity(fallback);
            }
        });
    }
}
