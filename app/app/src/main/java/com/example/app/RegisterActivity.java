package com.example.app;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText usernameField, passwordField, typeField, idField, emailField;
    private Button registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        usernameField = findViewById(R.id.username);
        passwordField = findViewById(R.id.password);
        typeField = findViewById(R.id.type);
        idField = findViewById(R.id.id);
        emailField = findViewById(R.id.email);
        registerButton = findViewById(R.id.register);

        registerButton.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {
        String username = usernameField.getText().toString();
        String password = passwordField.getText().toString();
        String type = typeField.getText().toString();
        String id = idField.getText().toString();
        String email = emailField.getText().toString();

        if (username.isEmpty() || password.isEmpty() || type.isEmpty() || id.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences prefs = getSharedPreferences("UserAccounts", MODE_PRIVATE);
        if (prefs.contains(username)) {
            Toast.makeText(this, "Username already exists", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(username + "_password", password);
        editor.putString(username + "_type", type);
        editor.putString(username + "_id", id);
        editor.putString(username + "_email", email);
        editor.apply();

        Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show();
        finish();
    }
}