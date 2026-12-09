package com.cobarte.nuorderingsystem;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private ImageButton btnToggleLoginPassword;
    private Button btnLogin;
    private TextView tvForgotPassword;
    private Button btnCreateAccount;

    private boolean isLoginPasswordVisible = false;

    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnToggleLoginPassword = findViewById(R.id.btnToggleLoginPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);

        btnToggleLoginPassword.setOnClickListener(v -> {
            isLoginPasswordVisible = !isLoginPasswordVisible;
            if (isLoginPasswordVisible) {
                etPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                btnToggleLoginPassword.setImageResource(R.drawable.ic_eye_open);
            } else {
                etPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                btnToggleLoginPassword.setImageResource(R.drawable.ic_eye_closed);
            }
            etPassword.setSelection(etPassword.getText().length());
        });

        btnLogin.setOnClickListener(v -> handleLogin());
        tvForgotPassword.setOnClickListener(v -> handleForgotPassword());
        btnCreateAccount.setOnClickListener(v -> handleCreateAccount());

        tvForgotPassword.setOnHoverListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_HOVER_ENTER:
                    setUnderlined(tvForgotPassword, true);
                    break;
                case MotionEvent.ACTION_HOVER_EXIT:
                    setUnderlined(tvForgotPassword, false);
                    break;
            }
            return false;
        });

        tvForgotPassword.setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    setUnderlined(tvForgotPassword, true);
                    break;
                case MotionEvent.ACTION_UP:
                case MotionEvent.ACTION_CANCEL:
                    setUnderlined(tvForgotPassword, false);
                    break;
            }
            return false;
        });
    }

    private void setUnderlined(TextView textView, boolean underlined) {
        if (underlined) {
            textView.setPaintFlags(textView.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);
        } else {
            textView.setPaintFlags(textView.getPaintFlags() & (~Paint.UNDERLINE_TEXT_FLAG));
        }
    }

    private void handleLogin() {
        String enteredLogin = etUsername.getText().toString().trim();
        String enteredPassword = etPassword.getText().toString().trim();

        if (TextUtils.isEmpty(enteredLogin)) {
            etUsername.setError("Email or username is required");
            etUsername.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(enteredPassword)) {
            etPassword.setError("Password is required");
            etPassword.requestFocus();
            return;
        }

        SharedPreferences prefs = getSharedPreferences("NUOrderingPrefs", MODE_PRIVATE);
        String savedEmail = prefs.getString("SAVED_EMAIL", null);
        String savedFullName = prefs.getString("SAVED_FULL_NAME", null);
        String savedPassword = prefs.getString("SAVED_PASSWORD", null);

        if (savedEmail == null || savedPassword == null) {
            Toast.makeText(this, "No account found. Please create a new account first.", Toast.LENGTH_LONG).show();
            return;
        }

        boolean userMatches = enteredLogin.equalsIgnoreCase(savedEmail)
                || (savedFullName != null && enteredLogin.equalsIgnoreCase(savedFullName));

        if (userMatches && enteredPassword.equals(savedPassword)) {
            etPassword.setText("");
            Intent intent = new Intent(MainActivity.this, HomeActivity.class);
            startActivity(intent);
        } else {
            etPassword.setError("Invalid email/username or password");
            etPassword.requestFocus();
        }
    }

    private void handleForgotPassword() {
        etUsername.setError(null);
        etPassword.setError(null);
        Intent intent = new Intent(MainActivity.this, ForgotPasswordActivity.class);
        startActivity(intent);
    }

    private void handleCreateAccount() {
        etUsername.setError(null);
        etPassword.setError(null);
        Intent intent = new Intent(MainActivity.this, RegistrationActivity.class);
        startActivity(intent);
    }
}