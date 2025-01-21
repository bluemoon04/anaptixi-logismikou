package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.app.domain.Broker;
import com.example.app.domain.GeneralAccount;
import com.example.app.domain.StockQuantity;
import com.example.app.domain.investor;

import java.util.List;
import java.util.Map;

public class BrokerPortfolioActivity extends AppCompatActivity {

    private TextView balanceTextView;
    private TextView managedClientsTextView;
    private TextView investmentsTextView;
    private Button btnWallet;
    private Button btnTrade;
    private Button btnViewInvestments;
    private Button btnLogout;
    private Button btnMoneyTransfer;
    private Button btn_display_stocks;

    private Broker currentBroker;

    private String username;
    private WalletDatabaseHelper walletDatabaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_broker_portfolio);

        // Get username from Intent
        username = getIntent().getStringExtra("username");

        // Retrieve broker object
        currentBroker = (Broker) GeneralAccount.getAccount(username);
        if (currentBroker == null) {
            Toast.makeText(this, "Broker not found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Initialize views
        balanceTextView = findViewById(R.id.balanceTextView);
        managedClientsTextView = findViewById(R.id.managedClientsTextView);
        investmentsTextView = findViewById(R.id.investmentsTextView);
        btnWallet = findViewById(R.id.btnWallet);
        btnViewInvestments = findViewById(R.id.btnViewInvestments);
        btnTrade = findViewById(R.id.btnTrade);
        btnMoneyTransfer = findViewById(R.id.btnMoneyTransfer );
        walletDatabaseHelper = new WalletDatabaseHelper(this);
        currentBroker.getWallet().setBalance(walletDatabaseHelper.getBalance(username));


        btnLogout = findViewById(R.id.btnLogout);

        // Display initial data
        displayBrokerDetails();

        // Wallet activity
        btnWallet.setOnClickListener(v -> {
            Intent walletIntent = new Intent(BrokerPortfolioActivity.this, walletActivity.class);
            walletIntent.putExtra("username", username); // Pass username
            startActivity(walletIntent);
        });
        btnMoneyTransfer.setOnClickListener(v -> {
            Intent walletIntent = new Intent(BrokerPortfolioActivity.this, MoneyTransferActivity.class);
            walletIntent.putExtra("username", username); // Pass username
            startActivity(walletIntent);
        });

        btnTrade.setOnClickListener(v -> {
            Intent walletIntent = new Intent(BrokerPortfolioActivity.this, BrokerStockQuantityActivity.class);
            walletIntent.putExtra("username", username); // Pass username
            startActivity(walletIntent);
        });

        // Add client

        // View investments
        btnViewInvestments.setOnClickListener(v -> viewInvestments());

        // Logout
        btnLogout.setOnClickListener(v -> {
            Intent logoutIntent = new Intent(BrokerPortfolioActivity.this, SignInActivity.class);
            startActivity(logoutIntent);
            finish();
        });
    }
    @Override
    protected void onResume() {
        super.onResume();
        reloadBrokerData();
        displayBrokerDetails();
    }

    private void reloadBrokerData() {
        // Reload the broker object from the database
        currentBroker = (Broker) GeneralAccount.getAccount(username);
        if (currentBroker != null) {
            currentBroker.loadInvestments(new DatabaseHelper(this));
        }
    }


    private void displayBrokerDetails() {
        currentBroker.loadInvestments(new DatabaseHelper(this));

        // Display wallet balance
        double balance = currentBroker.getWallet().getBalance();
        balanceTextView.setText("Balance: $" + balance);

        // Display managed clients
        List<investor> managedClients = currentBroker.getManagedClients();
        StringBuilder clientsInfo = new StringBuilder("Managed Clients:\n");
        for (investor client : managedClients) {
            clientsInfo.append("- ").append(client.getUsername()).append("\n");
        }
        managedClientsTextView.setText(clientsInfo.toString());

        // Display investments
        StringBuilder investmentsInfo = new StringBuilder("Investments:\n");
        currentBroker.getInvestments().forEach((client, amount) -> {
            investmentsInfo.append("- ").append(client.getUsername())
                    .append(": $").append(amount).append("\n");
        });
        investmentsTextView.setText(investmentsInfo.toString());
    }


    private void viewInvestments() {
        // Display detailed investments for all clients
        StringBuilder details = new StringBuilder("Detailed Investments:\n");
        currentBroker.getInvestments().forEach((client, amount) -> {
            details.append(client.getUsername())
                    .append(": $").append(amount).append("\n");
        });

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Investments");
        builder.setMessage(details.toString());
        builder.setPositiveButton("OK", null);
        builder.show();
    }

}
