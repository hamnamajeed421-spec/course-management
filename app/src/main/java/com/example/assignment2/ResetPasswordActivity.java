package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ResetPasswordActivity extends AppCompatActivity {

    private TextInputLayout tilNew, tilConfirm;
    private TextInputEditText etNew, etConfirm;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        session = new SessionManager(this);
        tilNew = findViewById(R.id.tilNew);
        tilConfirm = findViewById(R.id.tilConfirm);
        etNew = findViewById(R.id.etNew);
        etConfirm = findViewById(R.id.etConfirm);
        Button btnReset = findViewById(R.id.btnReset);

        btnReset.setOnClickListener(v -> resetPassword());
    }

    private void resetPassword() {
        tilNew.setError(null);
        tilConfirm.setError(null);

        String newPass = etNew.getText() == null ? "" : etNew.getText().toString();
        String confirm = etConfirm.getText() == null ? "" : etConfirm.getText().toString();

        boolean valid = true;
        if (TextUtils.isEmpty(newPass)) {
            tilNew.setError("New password is required");
            valid = false;
        } else if (newPass.length() < 6) {
            tilNew.setError("Password must be at least 6 characters");
            valid = false;
        }
        if (TextUtils.isEmpty(confirm)) {
            tilConfirm.setError("Please confirm your password");
            valid = false;
        } else if (!confirm.equals(newPass)) {
            tilConfirm.setError("Passwords do not match");
            valid = false;
        }
        if (!valid) return;

        session.updatePassword(newPass);
        Toast.makeText(this, "Password reset successful. Please login.", Toast.LENGTH_LONG).show();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}
