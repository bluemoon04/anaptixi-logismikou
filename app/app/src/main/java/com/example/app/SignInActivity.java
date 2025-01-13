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

public class SignInActivity extends AppCompatActivity implements SignInView {
    private SignInPresenter presenter;
    private EditText etUsername;
    private EditText etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        GeneralAccount.initializeDatabase(this);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        Button btnSignIn = findViewById(R.id.btnSignIn);
        Button btnRegister = findViewById(R.id.btnRegister);

        presenter = new SignInPresenter(this);

        btnSignIn.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            presenter.handleSignIn(username, password);
        });

        btnRegister.setOnClickListener(v -> presenter.navigateToRegister());
    }

    @Override
    public void showSignInSuccess(String username) {
        Toast.makeText(this, "Sign-in successful", Toast.LENGTH_SHORT).show();
        Intent intent;
        GeneralAccount account = GeneralAccount.getAccount(username);
        if (account instanceof Broker) {
            intent = new Intent(this, BrokerPortfolioActivity.class);
        } else if (account instanceof investor) {
            intent = new Intent(this, PortfolioActivity.class);
        } else {
            Toast.makeText(this, "Unknown account type.", Toast.LENGTH_SHORT).show();
            return;
        }
        intent.putExtra("username", username);
        startActivity(intent);
        finish();
    }

    @Override
    public void showSignInError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void navigateToRegister() {
        Intent intent = new Intent(this, RegisterActivity.class);
        startActivity(intent);
    }
}
