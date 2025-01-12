package com.example.app;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.app.domain.Broker;
import com.example.app.domain.GeneralAccount;
import com.example.app.domain.MoneyTransfer;
import com.example.app.domain.investor;

import java.util.ArrayList;
import java.util.List;

public class MoneyTransferActivity extends AppCompatActivity {

    private TextView senderBalanceTextView;
    private Spinner brokerSpinner;
    private EditText transferAmountEditText;
    private Button transferButton;
    private Button backToWalletButton;

    private String username;
    private WalletDatabaseHelper walletDatabaseHelper;
    private DatabaseHelper databaseHelper;
    private investor currentInvestor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stock_transfer);

        // Initialize views
        senderBalanceTextView = findViewById(R.id.receiverBalanceTextView);
        brokerSpinner = findViewById(R.id.brokerSpinner);
        transferAmountEditText = findViewById(R.id.transferAmountEditText);
        transferButton = findViewById(R.id.transferButton);
        backToWalletButton = findViewById(R.id.backToWalletButton);

        // Initialize database helpers
        walletDatabaseHelper = new WalletDatabaseHelper(this);
        databaseHelper = new DatabaseHelper(this);

        // Get username from Intent
        username = getIntent().getStringExtra("username");
        if (TextUtils.isEmpty(username)) {
            Toast.makeText(this, "Username not provided.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Initialize current investor
        investor account = (investor) databaseHelper.getAccount(username);
        if (account instanceof investor) {
            currentInvestor = (investor) account;
        } else {
            Toast.makeText(this, "Invalid account type for username.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Populate broker spinner
        populateBrokerSpinner();

        // Display the initial balance
        updateBalance();

        // Set up transfer button functionality
        transferButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleTransfer();
            }
        });

        // Set up back-to-wallet button functionality
        backToWalletButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Close the activity and return to the previous screen
            }
        });
    }

    private void updateBalance() {
        // Get balance from WalletDatabaseHelper
        double balance = walletDatabaseHelper.getBalance(username);
        currentInvestor.getWallet().setBalance(balance);
        senderBalanceTextView.setText("Sender Balance: $" + balance);
    }

    private void populateBrokerSpinner() {
        // Fetch brokers from the database
        List<String> brokers = databaseHelper.getBrokers();
        if (brokers.isEmpty()) {
            Toast.makeText(this, "No brokers available.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create adapter for spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, brokers);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        brokerSpinner.setAdapter(adapter);
    }

    private void handleTransfer() {
        // Get the selected broker
        String selectedBrokerUsername = brokerSpinner.getSelectedItem().toString();

        // Get the transfer amount input
        String transferAmountText = transferAmountEditText.getText().toString().trim();

        if (TextUtils.isEmpty(transferAmountText)) {
            Toast.makeText(this, "Please enter an amount to transfer.", Toast.LENGTH_SHORT).show();
            return;
        }

        double amountToTransfer;
        try {
            amountToTransfer = Double.parseDouble(transferAmountText);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid amount entered.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (amountToTransfer <= 0) {
            Toast.makeText(this, "Amount must be greater than zero.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Get current balance
        double currentBalance = walletDatabaseHelper.getBalance(username);
        if (currentBalance < amountToTransfer) {
            Toast.makeText(this, "Insufficient funds in sender's wallet.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Fetch broker details
        Broker brokerAccount = databaseHelper.getBroker(selectedBrokerUsername);
        if (!(brokerAccount instanceof Broker)) {
            Toast.makeText(this, "Selected account is not a broker.", Toast.LENGTH_SHORT).show();
            return;
        }
        Broker selectedBroker = (Broker) brokerAccount;
        if (selectedBroker == null) {
            Toast.makeText(this, "Selected broker not found.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Execute the transfer using MoneyTransfer
        MoneyTransfer moneyTransfer = new MoneyTransfer(currentInvestor, selectedBroker, amountToTransfer);
        if(moneyTransfer.executeTransfer(databaseHelper)){
            Toast.makeText(this, "Transfer successful to " + selectedBrokerUsername + "!"+ selectedBroker.getInvestments().isEmpty(), Toast.LENGTH_SHORT).show();
            walletDatabaseHelper.withdraw(username, amountToTransfer);
            walletDatabaseHelper.deposit(selectedBrokerUsername, amountToTransfer);
            updateBalance();

        }else{
            if(selectedBroker.getMinimumAmount()>amountToTransfer){
                Toast.makeText(this, "The " + selectedBrokerUsername + " doesn't except less than"+selectedBroker.getMinimumAmount(), Toast.LENGTH_SHORT).show();
            }else{
                Toast.makeText(this, "Insufficient funds in sender's wallet. "+currentInvestor.getWallet().getBalance(), Toast.LENGTH_SHORT).show();
            }
        }

        // Update the database

        // Update the balance on the UI

        // Notify the user of successful transfer

    }
}
