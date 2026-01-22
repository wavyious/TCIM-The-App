package com.example.tcim_theapp;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class FormActivity extends AppCompatActivity {



    private WebView formWebView;
    private Button openFormButton;
    private View formCard;  // Add this

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        formWebView = findViewById(R.id.googleFormWebView);
        openFormButton = findViewById(R.id.openFormButton);
        formCard = findViewById(R.id.formCard);

        formWebView.setWebViewClient(new WebViewClient());
        formWebView.getSettings().setJavaScriptEnabled(true);
        formWebView.getSettings().setDomStorageEnabled(true);
        openFormButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                formWebView.setVisibility(View.VISIBLE);
                formCard.setVisibility(View.GONE);
                openFormButton.setVisibility(View.GONE);

                String googleFormUrl = "https://docs.google.com/forms/d/e/1FAIpQLSfh8BH5soR-S-WsbnToDUa2ydhxu50_9PEtHy04Z8SNHDAplw/viewform";
                formWebView.loadUrl(googleFormUrl);
            }
        });
    }

    }
