package com.example.tcim_theapp;


import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.Arrays;
import java.util.List;

public class OfflineActivity extends AppCompatActivity {

    static class ContactPerson {
        String name;
        String location;
        String phone;
        int imageResId;

        ContactPerson(String name, String location, String phone, int imageResId) {
            this.name = name;
            this.location = location;
            this.phone = phone;
            this.imageResId = imageResId;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offline);

        addContactImages(findViewById(R.id.manoubaContacts), Arrays.asList(
                new ContactPerson("Fatma", "Moncef Bey", "+21622334556", R.drawable.fatma),
                new ContactPerson("Moktada", "Technopole", "+21698123456", R.drawable.mok),
                new ContactPerson("Aziz", "Oued Ellil", "+21698123456", R.drawable.nacer),
                new ContactPerson("Eya", "Moncef Bey", "+21698123456", R.drawable.eya),
                new ContactPerson("Ahmed", "Moncef Bey", "+21698123456", R.drawable.boty),
                new ContactPerson("Safe", "Technopole", "+21698123456", R.drawable.safe)

                ));

        addContactImages(findViewById(R.id.arianaContacts), Arrays.asList(
                new ContactPerson("Roua", "Ghazala", "+21655111222", R.drawable.roua),
                new ContactPerson("Yosr", "Ghazala", "+21655111222", R.drawable.yosr),
                new ContactPerson("Chaima", "Manezah", "+21655111222", R.drawable.jerbi)
        ));

        addContactImages(findViewById(R.id.benarousContacts), Arrays.asList(
                new ContactPerson("Khalil", "Mohammedia", "+21629998877", R.drawable.khalil),
                new ContactPerson("Sabrine", "Mourouj", "+21622334455", R.drawable.sabrine),
                new ContactPerson("Saif", "Mourouj", "+21622334455", R.drawable.saif),
                new ContactPerson("Adam", "Rades", "+21622334455", R.drawable.adam)
                ));

        addContactImages(findViewById(R.id.tunisContacts), Arrays.asList(
                new ContactPerson("Chaima", "La Marsa", "+21621001234", R.drawable.chaima),
                new ContactPerson("Nour", "Aouina", "+21622334455", R.drawable.nour),
                new ContactPerson("Balkis", "Aouina", "+21622334455", R.drawable.beki)
                ));

        ImageView mapsCard = findViewById(R.id.mapsCard);
        mapsCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri mapUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=ISCAE+Manouba");
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, mapUri);
                startActivity(mapIntent);
            }
        });

    }

    private void addContactImages(LinearLayout container, List<ContactPerson> contacts) {
        for (ContactPerson contact : contacts) {
            LinearLayout itemLayout = new LinearLayout(this);
            itemLayout.setOrientation(LinearLayout.VERTICAL);
            itemLayout.setGravity(android.view.Gravity.CENTER);
            LinearLayout.LayoutParams itemParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            itemParams.setMargins(16, 8, 16, 8);
            itemLayout.setLayoutParams(itemParams);

            ImageView imageView = new ImageView(this);
            LinearLayout.LayoutParams imageParams = new LinearLayout.LayoutParams(200, 200);
            imageView.setLayoutParams(imageParams);
            imageView.setImageResource(contact.imageResId);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setBackground(ContextCompat.getDrawable(this, R.drawable.circular_bg));
            imageView.setPadding(6, 6, 6, 6);
            imageView.setClipToOutline(true);
            imageView.setOnClickListener(v -> showContactDialog(contact));

            android.widget.TextView nameText = new android.widget.TextView(this);
            nameText.setText(contact.name);
            nameText.setTextSize(14f);
            nameText.setTextColor(ContextCompat.getColor(this, R.color.colorText));
            nameText.setGravity(android.view.Gravity.CENTER);
            nameText.setMaxLines(1);
            nameText.setEllipsize(android.text.TextUtils.TruncateAt.END);

            itemLayout.addView(imageView);
            itemLayout.addView(nameText);

            container.addView(itemLayout);
        }
    }


    private void showContactDialog(ContactPerson contact) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(contact.name);
        builder.setMessage("📍 Location: " + contact.location + "\n📞 Phone: " + contact.phone);
        builder.setPositiveButton("Call", (dialog, which) -> {
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + contact.phone));
            startActivity(intent);
        });
        builder.setNegativeButton("Close", null);
        builder.show();
    }
}
