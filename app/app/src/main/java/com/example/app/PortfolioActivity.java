package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.app.domain.GeneralAccount;
import com.example.app.domain.Transaction;
import com.example.app.domain.Wallet;
import com.example.app.domain.investor;

import java.io.Serializable;
import java.util.List;

public class PortfolioActivity extends AppCompatActivity {

    private TextView balanceTextView;
    private TextView transactionsTextView;
    private Button btnWallet;
    private Button btnTransferMoney;
    private Button  btnAutomaticTrading;
    private investor currentInvestor;
    private String username;
    private WalletDatabaseHelper walletDatabaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_portfolio);

        // Get username from Intent
        username = getIntent().getStringExtra("username");

        balanceTextView = findViewById(R.id.balanceTextView);
        transactionsTextView = findViewById(R.id.transactionsTextView);
        btnWallet = findViewById(R.id.btnWallet);
        btnTransferMoney = findViewById(R.id.btnTransferMoney);
        Button btnTrade = findViewById(R.id.btnTrade);
        Button btnStockQuantity = findViewById(R.id.btnStockQuantity);
        Button btnlogout = findViewById(R.id.btnlogout);
        Button btnAutomaticTrading = findViewById(R.id.btnAutomaticTrading);
        walletDatabaseHelper = new WalletDatabaseHelper(this);

        // Display user's balance and transactions
        displayAccountDetails(username);
        String username = getIntent().getStringExtra("username");
        currentInvestor = (investor) GeneralAccount.getAccount(username);




        btnTrade.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Launch the StockListActivity
                Intent stockListIntent = new Intent(PortfolioActivity.this, StockListActivity.class);
                startActivity(stockListIntent);
            }
        });

        btnAutomaticTrading.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentInvestor == null) {
                    Toast.makeText(PortfolioActivity.this, "Investor data is missing.", Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent Automatic_Buy_Sell_intent = new Intent(PortfolioActivity.this, Automatic_Buy_Sell_Activity.class);
                Automatic_Buy_Sell_intent.putExtra("username", username); // Pass the investor object
                startActivity(Automatic_Buy_Sell_intent);
            }
        });

        // Go to wallet activity
        btnWallet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent walletIntent = new Intent(PortfolioActivity.this, walletActivity.class);
                walletIntent.putExtra("username", username); // Pass the username to wallet activity
                startActivity(walletIntent); // Start the wallet activity
            }
        });

        btnTransferMoney.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent TransferMoneyIntent = new Intent(PortfolioActivity.this, MoneyTransferActivity.class);
                TransferMoneyIntent.putExtra("username", username); // Pass the username to wallet activity
                startActivity(TransferMoneyIntent); // Start the wallet activity
            }
        });

        btnStockQuantity.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    Intent walletIntent = new Intent(PortfolioActivity.this, StockQuantityActivity.class);
                    walletIntent.putExtra("username", username); // Pass the username to wallet activity
                    startActivity(walletIntent); // Start the wallet activity
                }
            });

        btnlogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Launch the StockListActivity
                Intent stockListIntent = new Intent(PortfolioActivity.this, SignInActivity.class);
                startActivity(stockListIntent);
            }
        }


        );



    }

    private void displayAccountDetails(String username) {
        // Get the balance from the WalletDatabaseHelper
        double balance = walletDatabaseHelper.getBalance(username);

        Wallet wallet = new Wallet();
        balanceTextView.setText("Balance: $" + balance);

        GeneralAccount account = GeneralAccount.getAccount(username);
        // Get the transactions from the WalletDatabaseHelper
        if (account != null) {
            // Get wallet of the account

            // Display transactions
            StringBuilder transactionInfo = new StringBuilder("Transactions: \n");
            for (Transaction transaction : wallet.getTransaction()) {
                transactionInfo.append("Amount: $").append(transaction.getQuantity())
                        .append(" Type: ").append(transaction.getTransactionType()).append("\n");
            }
            transactionsTextView.setText(transactionInfo.toString());
        } else {
            Toast.makeText(this, "Account not found", Toast.LENGTH_SHORT).show();
        }
    }
}
