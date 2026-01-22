package com.example.tcim_theapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
public class OnboardingQ2Activity extends AppCompatActivity {
    EditText input; Button next;
    String name;
    @Override protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_onboarding_q2);
        name = getIntent().getStringExtra("name");
        input = findViewById(R.id.inputField);
        next  = findViewById(R.id.nextButton);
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
            Intent i = new Intent(OnboardingQ2Activity.this, OnboardingQ3Activity.class);
            i.putExtra("name", name);

            try {
                int parsedAge = Integer.parseInt(input.getText().toString().trim());
                i.putExtra("age", parsedAge);
            } catch (NumberFormatException e) {
                input.setError("Please enter a valid number");
                return;
            }

            startActivity(i);
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

    }
}
