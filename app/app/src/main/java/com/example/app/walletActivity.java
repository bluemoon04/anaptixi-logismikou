package com.example.app;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.app.domain.Broker;
import com.example.app.domain.GeneralAccount;
import com.example.app.domain.investor;

public class walletActivity extends AppCompatActivity {

    private EditText amountEditText;
    private TextView balanceTextView;
    private WalletDatabaseHelper walletDatabaseHelper;
    private String username;
    private GeneralAccount currentAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wallet);

        walletDatabaseHelper = new WalletDatabaseHelper(this);
        amountEditText = findViewById(R.id.amountEditText);
        balanceTextView = findViewById(R.id.balanceTextView);

        Button btn_portofolio = findViewById(R.id.btn_portofolio);
        Button depositButton = findViewById(R.id.depositButton);
        Button withdrawButton = findViewById(R.id.withdrawButton);
        Button showBalanceButton = findViewById(R.id.showBalanceButton);

        // Get the username from the intent
        username = getIntent().getStringExtra("username");
        currentAccount = GeneralAccount.getAccount(username);

        if (currentAccount == null) {
            Toast.makeText(this, "Account not found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Handle deposit action
        depositButton.setOnClickListener(v -> handleDeposit());

        // Handle withdraw action
        withdrawButton.setOnClickListener(v -> handleWithdraw());

        // Show current balance
        showBalanceButton.setOnClickListener(v -> updateBalance());

        // Navigate to portfolio activity
        btn_portofolio.setOnClickListener(v -> {
            if (currentAccount instanceof investor) {
                Intent intent = new Intent(walletActivity.this, PortfolioActivity.class);
                intent.putExtra("username", username);
                startActivity(intent);
            }else {
                Intent intent = new Intent(walletActivity.this, BrokerPortfolioActivity.class);
                intent.putExtra("username", username);
                startActivity(intent);
            }
        });

        // Initially update balance
        updateBalance();
    }

    private void handleDeposit() {
        double amount;
        try {
            amount = Double.parseDouble(amountEditText.getText().toString());
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid amount entered.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (amount <= 0) {
            Toast.makeText(this, "Please enter a positive amount.", Toast.LENGTH_SHORT).show();
            return;
        }

        walletDatabaseHelper.deposit(username, amount);

        if (currentAccount instanceof investor) {
            ((investor) currentAccount).addMoney(amount);
        } else if (currentAccount instanceof Broker) {
            ((Broker) currentAccount).addMoney(amount);
        }

        updateBalance();
        Toast.makeText(this, "Deposited $" + amount, Toast.LENGTH_SHORT).show();
    }

    private void handleWithdraw() {
        double amount;
        try {
            amount = Double.parseDouble(amountEditText.getText().toString());
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid amount entered.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (amount <= 0) {
            Toast.makeText(this, "Please enter a positive amount.", Toast.LENGTH_SHORT).show();
            return;
        }

        double currentBalance = walletDatabaseHelper.getBalance(username);
        if (amount > currentBalance) {
            Toast.makeText(this, "Insufficient balance.", Toast.LENGTH_SHORT).show();
            return;
        }

        walletDatabaseHelper.withdraw(username, amount);

        if (currentAccount instanceof investor) {
            ((investor) currentAccount).withdrawMoney(amount);
        } else if (currentAccount instanceof Broker) {
            ((Broker) currentAccount).withdrawMoney(amount);
        }

        updateBalance();
        Toast.makeText(this, "Withdrew $" + amount, Toast.LENGTH_SHORT).show();
    }

    private void updateBalance() {
        double balance = walletDatabaseHelper.getBalance(username);
        balanceTextView.setText("Balance: $" + balance);

        if (currentAccount instanceof investor) {
            ((investor) currentAccount).getWallet().setBalance(balance);
        } else if (currentAccount instanceof Broker) {
            ((Broker) currentAccount).getWallet().setBalance(balance);
        }
    }
}
