package com.example.tcim_theapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class OnboardingQ3Activity extends AppCompatActivity {
    EditText input;
    Button next;
    String name;
    int age;


    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_onboarding_q3);

        name = getIntent().getStringExtra("name");
        age = getIntent().getIntExtra("age", 0);

        input = findViewById(R.id.inputField);
        next = findViewById(R.id.nextButton);

        input.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                boolean ok = s.toString().trim().length() > 0;
                next.setEnabled(ok);
                next.setAlpha(ok ? 1f : 0.5f);
            }
        });

        next.setOnClickListener(v -> {
            Intent i = new Intent(OnboardingQ3Activity.this, OnboardingQ4Activity.class);
            i.putExtra("name", name);
            i.putExtra("age", age);
            i.putExtra("university", input.getText().toString().trim());
            startActivity(i);
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });
    }
}

