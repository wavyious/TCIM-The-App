package com.example.tcim_theapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class OnboardingQ4Activity extends AppCompatActivity {

    EditText input;
    Button next;
    String name, age, uni;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding_q4);

        name = getIntent().getStringExtra("name");
        age = String.valueOf(getIntent().getIntExtra("age", -1));
        uni = getIntent().getStringExtra("university");

        input = findViewById(R.id.inputField);
        next = findViewById(R.id.nextButton);

        next.setEnabled(false);
        next.setAlpha(0.5f);

        input.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                boolean ok = !s.toString().trim().isEmpty();
                next.setEnabled(ok);
                next.setAlpha(ok ? 1f : 0.5f);
            }
        });

        next.setOnClickListener(v -> {
            String heard = input.getText().toString().trim();
            String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

            Map<String, Object> data = new HashMap<>();
            data.put("name", name.trim());
            data.put("age", age.trim());
            data.put("university", uni != null ? uni.trim() : "");
            data.put("discovery", heard);

            FirebaseFirestore.getInstance()
                    .collection("users")
                    .document(uid)
                    .set(data)
                    .addOnSuccessListener(a -> {
                        Toast.makeText(this, "Onboarding saved!", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(this, OnboardingCompleteActivity.class));
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        Log.e("FirestoreError", "Write failed", e);
                        Toast.makeText(this, "Save failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    });
        });
    }
}
