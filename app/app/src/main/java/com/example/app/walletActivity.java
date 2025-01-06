package com.example.app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class walletActivity extends AppCompatActivity {

    private EditText amountEditText;
    private TextView balanceTextView;
    private WalletDatabaseHelper walletDatabaseHelper;
    private String username; // Store the current user's username

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wallet);

        walletDatabaseHelper = new WalletDatabaseHelper(this);
        amountEditText = findViewById(R.id.amountEditText);
        balanceTextView = findViewById(R.id.balanceTextView);

        // Get the username from the intent
        username = getIntent().getStringExtra("username");

        Button depositButton = findViewById(R.id.depositButton);
        Button withdrawButton = findViewById(R.id.withdrawButton);
        Button showBalanceButton = findViewById(R.id.showBalanceButton);

        // Handle deposit action
        depositButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double amount = Double.parseDouble(amountEditText.getText().toString());
                walletDatabaseHelper.deposit(username, amount);
                updateBalance();
            }
        });

        // Handle withdraw action
        withdrawButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double amount = Double.parseDouble(amountEditText.getText().toString());
                walletDatabaseHelper.withdraw(username, amount);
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

        // Initially update balance
        updateBalance();
    }

    private void updateBalance() {
        double balance = walletDatabaseHelper.getBalance(username);
        balanceTextView.setText("Balance: $" + balance);
    }
}