package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.app.domain.GeneralAccount;
import com.example.app.domain.Broker;
import com.example.app.domain.investor;

public class SignInActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        // Initialize database
        GeneralAccount.initializeDatabase(this);

        EditText etUsername = findViewById(R.id.etUsername);
        EditText etPassword = findViewById(R.id.etPassword);
        Button btnSignIn = findViewById(R.id.btnSignIn);
        Button btnRegister = findViewById(R.id.btnRegister);

        // Sign-in button functionality
        btnSignIn.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // Validate input
            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(SignInActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Perform sign-in using GeneralAccount and database
            GeneralAccount account = GeneralAccount.getAccount(username);

            if (account != null && account.getPassword().equals(password)) {
                Toast.makeText(SignInActivity.this, "Sign-in successful", Toast.LENGTH_SHORT).show();

                // Determine account type and redirect
                if (account instanceof Broker) {
                    Intent brokerIntent = new Intent(SignInActivity.this, BrokerPortfolioActivity.class);
                    brokerIntent.putExtra("username", username); // Pass the username to the activity
                    startActivity(brokerIntent);
                } else if (account instanceof investor) {
                    Intent investorIntent = new Intent(SignInActivity.this, PortfolioActivity.class);
                    investorIntent.putExtra("username", username); // Pass the username to the activity
                    startActivity(investorIntent);
                } else {
                    Toast.makeText(SignInActivity.this, "Unknown account type.", Toast.LENGTH_SHORT).show();
                }
                finish(); // Close the SignInActivity to prevent navigating back to it
            } else {
                Toast.makeText(SignInActivity.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            }
        });

        // Redirect to RegisterActivity
        btnRegister.setOnClickListener(v -> {
            Intent registerIntent = new Intent(SignInActivity.this, RegisterActivity.class);
            startActivity(registerIntent);
        });
    }
}
