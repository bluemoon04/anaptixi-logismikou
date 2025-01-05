package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.app.domain.GeneralAccount;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize database
        GeneralAccount.initializeDatabase(this);

        EditText etUsername = findViewById(R.id.etUsername);
        EditText etPassword = findViewById(R.id.etPassword);
        EditText etType = findViewById(R.id.etType);
        EditText etEmail = findViewById(R.id.etEmail);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString();
                String password = etPassword.getText().toString();
                String type = etType.getText().toString();
                String email = etEmail.getText().toString();

                // Validate input fields
                if (username.isEmpty() || password.isEmpty() || type.isEmpty() || email.isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Generate a random ID for the new user
                int id = (int) (Math.random() * 10000);

                // Call the register method from GeneralAccount with database
                boolean success = GeneralAccount.register(username, password, type, id, email);

                if (success) {
                    Toast.makeText(RegisterActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();

                    // After successful registration, navigate to walletActivity
                    Intent intent = new Intent(RegisterActivity.this, walletActivity.class);
                    startActivity(intent); // Start walletActivity
                    finish(); // Close RegisterActivity
                } else {
                    Toast.makeText(RegisterActivity.this, "Username already exists", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}