package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.app.domain.Wallet;

public class walletActivity extends AppCompatActivity {

    private Wallet wallet;
    private EditText amountEditText;
    private TextView balanceTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wallet);

        wallet = new Wallet();  // Initialize the wallet
        amountEditText = findViewById(R.id.amountEditText);
        balanceTextView = findViewById(R.id.balanceTextView);

        Button depositButton = findViewById(R.id.depositButton);
        Button withdrawButton = findViewById(R.id.withdrawButton);
        Button showBalanceButton = findViewById(R.id.showBalanceButton);
        Button logOutButton = findViewById(R.id.logOutButton); // Log Out button

        // Handle deposit action
        depositButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double amount = Double.parseDouble(amountEditText.getText().toString());
                wallet.deposit(amount);
                updateBalance();
            }
        });

        // Handle withdraw action
        withdrawButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double amount = Double.parseDouble(amountEditText.getText().toString());
                wallet.withdraw(amount);
                updateBalance();
            }
        });

        // Show current balance
        showBalanceButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateBalance();
            }
        });

        // Log out action (return to SignInActivity)
        logOutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent signInIntent = new Intent(walletActivity.this, SignInActivity.class);
                startActivity(signInIntent); // Navigate to SignInActivity
                finish(); // Close walletActivity
            }
        });
    }

    private void updateBalance() {
        balanceTextView.setText("Balance: $" + wallet.getBalance());
    }
}