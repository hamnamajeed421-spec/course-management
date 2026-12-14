package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ForgotPasswordActivity extends AppCompatActivity {

    private TextInputLayout tilEmail;
    private TextInputEditText etEmail;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        session = new SessionManager(this);
        tilEmail = findViewById(R.id.tilEmail);
        etEmail = findViewById(R.id.etEmail);
        Button btnSend = findViewById(R.id.btnSend);
        TextView tvBack = findViewById(R.id.tvBack);

        btnSend.setOnClickListener(v -> sendRecovery());
        tvBack.setOnClickListener(v -> finish());
    }

    private void sendRecovery() {
        tilEmail.setError(null);
        String email = etEmail.getText() == null ? "" : etEmail.getText().toString().trim();

        if (TextUtils.isEmpty(email)) {
            tilEmail.setError("Email is required");
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.setError("Enter a valid email address");
            return;
        }
        if (!session.userExists(email)) {
            tilEmail.setError("No account is registered with this email");
            return;
        }

        // Simulated recovery: in a real app a reset link/OTP would be emailed.
        Toast.makeText(this, "Recovery link sent to " + email + " (simulated)", Toast.LENGTH_LONG).show();
        Intent intent = new Intent(this, ResetPasswordActivity.class);
        intent.putExtra("email", email);
        startActivity(intent);
        finish();
    }
}
