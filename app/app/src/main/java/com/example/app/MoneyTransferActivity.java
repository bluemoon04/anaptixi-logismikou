package com.example.app;

import android.os.Bundle;
import android.text.TextUtils;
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
import java.util.Map;

public class MoneyTransferActivity extends AppCompatActivity {

    private TextView senderBalanceTextView;
    private Spinner accountSpinner;
    private EditText transferAmountEditText;
    private Button transferButton;
    private Button backButton;

    private String username;
    private WalletDatabaseHelper walletDatabaseHelper;
    private DatabaseHelper databaseHelper;
    private GeneralAccount currentAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stock_transfer);

        // Initialize views
        senderBalanceTextView = findViewById(R.id.receiverBalanceTextView);
        accountSpinner = findViewById(R.id.accountSpinner);
        transferAmountEditText = findViewById(R.id.transferAmountEditText);
        transferButton = findViewById(R.id.transferButton);
        backButton = findViewById(R.id.backButton);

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

        // Initialize current account
        currentAccount = databaseHelper.getAccount(username);
        if (currentAccount == null) {
            Toast.makeText(this, "Account not found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Populate account spinner
        populateAccountSpinner();

        // Display the initial balance
        updateBalance();

        // Set up transfer button functionality
        transferButton.setOnClickListener(v -> handleTransfer());

        // Set up back button functionality
        backButton.setOnClickListener(v -> finish()); // Close the activity and return to the previous screen
    }

    private void updateBalance() {
        // Get balance from WalletDatabaseHelper
        double balance = walletDatabaseHelper.getBalance(username);
        if (currentAccount instanceof investor) {
            ((investor) currentAccount).getWallet().setBalance(balance);
        } else if (currentAccount instanceof Broker) {
            ((Broker) currentAccount).getWallet().setBalance(balance);
        }
        senderBalanceTextView.setText("Balance: $" + balance);
    }

    private void populateAccountSpinner() {
        List<String> accounts = new ArrayList<>();

        if (currentAccount instanceof Broker) {
            Broker broker = (Broker) currentAccount;
            broker.loadInvestments(databaseHelper);

            // Add managed clients (investors)
            for (Map.Entry<investor, Double> entry : broker.getInvestments().entrySet()) {
                accounts.add(entry.getKey().getUsername());
            }

            // Add other brokers
            List<String> brokers = databaseHelper.getBrokers();
            for (String brokerUsername : brokers) {
                if (!brokerUsername.equals(username)) { // Exclude the current broker
                    accounts.add(brokerUsername);
                }
            }
        } else if (currentAccount instanceof investor) {
            // Add brokers for investors
            accounts = databaseHelper.getBrokers();
        }

        if (accounts.isEmpty()) {
            Toast.makeText(this, "No accounts available for transactions.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create adapter for spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, accounts);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        accountSpinner.setAdapter(adapter);
    }

    private void handleTransfer() {
        // Get the selected account
        String selectedAccountUsername = accountSpinner.getSelectedItem().toString();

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
        GeneralAccount selectedAccount = databaseHelper.getAccount(selectedAccountUsername);
        if (selectedAccount == null) {
            Toast.makeText(this, "Selected account not found.", Toast.LENGTH_SHORT).show();
            return;
        }
        // Get current balance
        double currentBalance = walletDatabaseHelper.getBalance(username);
        if (currentBalance < amountToTransfer) {
            Toast.makeText(this, "Insufficient funds.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Fetch the selected account


        // Execute the transfer using appropriate method
        if (currentAccount instanceof investor && selectedAccount instanceof Broker) {
            // Investor to Broker
            MoneyTransfer moneyTransfer = new MoneyTransfer((investor) currentAccount, (Broker) selectedAccount, amountToTransfer);
            if (moneyTransfer.executeTransfer(databaseHelper)) {
                finalizeTransfer(selectedAccountUsername, amountToTransfer);
            } else {
                Toast.makeText(this, "Transfer failed. Check funds or account conditions.", Toast.LENGTH_SHORT).show();
            }
        } else if (currentAccount instanceof Broker && selectedAccount instanceof investor) {
            if(((Broker) currentAccount).getInvestments().get(selectedAccount)>= amountToTransfer) {
                MoneyTransfer moneyTransfer = new MoneyTransfer((investor) selectedAccount, (Broker) currentAccount, amountToTransfer);
                moneyTransfer.executeTransferbroker(databaseHelper);
                double old_money = ((Broker) currentAccount).getInvestments().get(selectedAccount);
                ((Broker) currentAccount).getInvestments().replace((investor) selectedAccount,old_money-amountToTransfer);
                Toast.makeText(this, ((Broker) currentAccount).getInvestments().get(selectedAccount)+"", Toast.LENGTH_SHORT).show();
                finalizeTransfer(selectedAccountUsername, amountToTransfer);
            }else{
                Toast.makeText(this, "Investors insufficient funds.", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Unsupported transfer type.", Toast.LENGTH_SHORT).show();
        }
    }

    private void finalizeTransfer(String selectedAccountUsername, double amountToTransfer) {
        walletDatabaseHelper.withdraw(username, amountToTransfer);
        walletDatabaseHelper.deposit(selectedAccountUsername, amountToTransfer);
        updateBalance();
        Toast.makeText(this, "Transfer successful to " + selectedAccountUsername + ".", Toast.LENGTH_SHORT).show();
    }
}
