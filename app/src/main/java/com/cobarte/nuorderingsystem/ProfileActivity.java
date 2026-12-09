package com.cobarte.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        TextView tvProfileName = findViewById(R.id.tvProfileName);
        TextView tvProfileAddress = findViewById(R.id.tvProfileAddress);
        TextView tvProfileEmail = findViewById(R.id.tvProfileEmail);
        TextView tvProfileContact = findViewById(R.id.tvProfileContact);
        Button btnConfirm = findViewById(R.id.btnConfirm);

        Intent incoming = getIntent();
        String fullName = incoming.getStringExtra("FULL_NAME");
        String address = incoming.getStringExtra("ADDRESS");
        String email = incoming.getStringExtra("EMAIL");
        String contactNo = incoming.getStringExtra("CONTACT_NO");
        String password = incoming.getStringExtra("PASSWORD");

        tvProfileName.setText(fullName);
        tvProfileAddress.setText(address);
        tvProfileEmail.setText(email);
        tvProfileContact.setText(contactNo);

        btnConfirm.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, ConfirmationActivity.class);
            intent.putExtra("FULL_NAME", fullName);
            intent.putExtra("ADDRESS", address);
            intent.putExtra("EMAIL", email);
            intent.putExtra("CONTACT_NO", contactNo);
            intent.putExtra("PASSWORD", password);
            startActivity(intent);
        });
    }
}