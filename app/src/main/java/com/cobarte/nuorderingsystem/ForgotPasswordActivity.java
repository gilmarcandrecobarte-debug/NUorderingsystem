package com.cobarte.nuorderingsystem;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText etResetEmail, etNewPassword, etConfirmNewPassword;
    private ImageButton btnToggleNewPassword, btnToggleConfirmNewPassword;
    private Button btnResetPassword, btnBackToLogin;

    private boolean isNewPasswordVisible = false;
    private boolean isConfirmNewPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        etResetEmail = findViewById(R.id.etResetEmail);
        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmNewPassword = findViewById(R.id.etConfirmNewPassword);
        btnToggleNewPassword = findViewById(R.id.btnToggleNewPassword);
        btnToggleConfirmNewPassword = findViewById(R.id.btnToggleConfirmNewPassword);
        btnResetPassword = findViewById(R.id.btnResetPassword);
        btnBackToLogin = findViewById(R.id.btnBackToLogin);

        btnToggleNewPassword.setOnClickListener(v -> {
            isNewPasswordVisible = !isNewPasswordVisible;
            togglePasswordVisibility(etNewPassword, btnToggleNewPassword, isNewPasswordVisible);
        });

        btnToggleConfirmNewPassword.setOnClickListener(v -> {
            isConfirmNewPasswordVisible = !isConfirmNewPasswordVisible;
            togglePasswordVisibility(etConfirmNewPassword, btnToggleConfirmNewPassword, isConfirmNewPasswordVisible);
        });

        btnResetPassword.setOnClickListener(v -> handlePasswordReset());
        btnBackToLogin.setOnClickListener(v -> finish());
    }

    private void togglePasswordVisibility(EditText editText, ImageButton toggleButton, boolean showPassword) {
        if (showPassword) {
            editText.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            toggleButton.setImageResource(R.drawable.ic_eye_open);
        } else {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            toggleButton.setImageResource(R.drawable.ic_eye_closed);
        }
        editText.setSelection(editText.getText().length());
    }

    private void handlePasswordReset() {
        String enteredIdentifier = etResetEmail.getText().toString().trim();
        String newPassword = etNewPassword.getText().toString().trim();
        String confirmNewPassword = etConfirmNewPassword.getText().toString().trim();

        if (TextUtils.isEmpty(enteredIdentifier)) {
            etResetEmail.setError("Email or full name is required");
            etResetEmail.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(newPassword)) {
            etNewPassword.setError("New password is required");
            etNewPassword.requestFocus();
            return;
        }
        if (!newPassword.equals(confirmNewPassword)) {
            etConfirmNewPassword.setError("Passwords do not match");
            etConfirmNewPassword.requestFocus();
            return;
        }

        SharedPreferences prefs = getSharedPreferences("NUOrderingPrefs", MODE_PRIVATE);
        String savedEmail = prefs.getString("SAVED_EMAIL", null);
        String savedFullName = prefs.getString("SAVED_FULL_NAME", null);

        if (savedEmail == null && savedFullName == null) {
            Toast.makeText(this, "No registered account found. Please create an account first.", Toast.LENGTH_LONG).show();
            return;
        }

        boolean matchesAccount = (savedEmail != null && enteredIdentifier.equalsIgnoreCase(savedEmail))
                || (savedFullName != null && enteredIdentifier.equalsIgnoreCase(savedFullName));

        if (!matchesAccount) {
            etResetEmail.setError("Account does not match registered records");
            etResetEmail.requestFocus();
            return;
        }

        prefs.edit().putString("SAVED_PASSWORD", newPassword).apply();
        Toast.makeText(this, "Password updated! Please log in with your new password.", Toast.LENGTH_LONG).show();
        finish();
    }
}