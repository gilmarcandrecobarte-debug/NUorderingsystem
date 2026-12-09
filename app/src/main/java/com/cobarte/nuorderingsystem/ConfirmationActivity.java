package com.cobarte.nuorderingsystem;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        TextView tvConfirmName = findViewById(R.id.tvConfirmName);
        TextView tvShareSummary = findViewById(R.id.tvShareSummary);
        Button btnHome = findViewById(R.id.btnHome);

        Intent incoming = getIntent();
        String fullName = incoming.getStringExtra("FULL_NAME");
        String address = incoming.getStringExtra("ADDRESS");
        String email = incoming.getStringExtra("EMAIL");
        String contactNo = incoming.getStringExtra("CONTACT_NO");
        String password = incoming.getStringExtra("PASSWORD");

        // Save registered account credentials to SharedPreferences
        SharedPreferences prefs = getSharedPreferences("NUOrderingPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("SAVED_FULL_NAME", fullName);
        editor.putString("SAVED_ADDRESS", address);
        editor.putString("SAVED_EMAIL", email);
        editor.putString("SAVED_CONTACT_NO", contactNo);
        editor.putString("SAVED_PASSWORD", password);
        editor.apply();

        tvConfirmName.setText(fullName);

        String summary = "NU Ordering System - Registration Summary\n"
                + "Name: " + fullName + "\n"
                + "Address: " + address + "\n"
                + "Email: " + email + "\n"
                + "Contact No.: " + contactNo;

        tvShareSummary.setText("Share summary\n\n" + summary);

        tvShareSummary.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "NU Ordering System Registration");
            shareIntent.putExtra(Intent.EXTRA_TEXT, summary);
            startActivity(Intent.createChooser(shareIntent, "Share Registration Summary"));
        });

        btnHome.setOnClickListener(v -> {
            Intent homeIntent = new Intent(ConfirmationActivity.this, MainActivity.class);
            homeIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(homeIntent);
            finish();
        });
    }
}