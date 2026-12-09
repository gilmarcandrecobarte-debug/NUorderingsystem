package com.cobarte.nuorderingsystem;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        TextView tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        TextView tvUserDetails = findViewById(R.id.tvUserDetails);
        Button btnLogout = findViewById(R.id.btnLogout);

        SharedPreferences prefs = getSharedPreferences("NUOrderingPrefs", MODE_PRIVATE);
        String fullName = prefs.getString("SAVED_FULL_NAME", "Student");
        String email = prefs.getString("SAVED_EMAIL", "");
        String address = prefs.getString("SAVED_ADDRESS", "");
        String contactNo = prefs.getString("SAVED_CONTACT_NO", "");

        tvWelcomeUser.setText("Welcome, " + fullName + "!");
        tvUserDetails.setText(
                "Account Information\n\n"
                        + "Email: " + email + "\n"
                        + "Contact No.: " + contactNo + "\n"
                        + "Address: " + address
        );

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}