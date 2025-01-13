package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PortfolioActivity extends AppCompatActivity implements PortfolioView {
    private TextView balanceTextView;
    private TextView transactionsTextView;
    private Button btnWallet;
    private Button btnTransferMoney;
    private Button btnAutomaticTrading;
    private PortfolioPresenter presenter;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_portfolio);

        balanceTextView = findViewById(R.id.balanceTextView);
        transactionsTextView = findViewById(R.id.transactionsTextView);
        btnWallet = findViewById(R.id.btnWallet);
        btnTransferMoney = findViewById(R.id.btnTransferMoney);
        btnAutomaticTrading = findViewById(R.id.btnAutomaticTrading);
        Button btnTrade = findViewById(R.id.btnTrade);
        Button btnStockQuantity = findViewById(R.id.btnStockQuantity);
        Button btnlogout = findViewById(R.id.btnlogout);

        WalletDatabaseHelper walletDatabaseHelper = new WalletDatabaseHelper(this);
        presenter = new PortfolioPresenter(this, walletDatabaseHelper);

        username = getIntent().getStringExtra("username");
        if (username != null && !username.isEmpty()) {
            presenter.loadAccountDetails(username);
        } else {
            Toast.makeText(this, "Username not provided.", Toast.LENGTH_LONG).show();
            finish();
        }

        btnWallet.setOnClickListener(v -> presenter.onWalletButtonClick(username));
        btnTransferMoney.setOnClickListener(v -> presenter.onTransferMoneyButtonClick(username));
        btnAutomaticTrading.setOnClickListener(v -> presenter.onAutomaticTradingButtonClick(username));
        btnTrade.setOnClickListener(v -> presenter.onStockListButtonClick(username));
        btnStockQuantity.setOnClickListener(v -> presenter.onStockQuantityButtonClick(username));
        btnlogout.setOnClickListener(v -> presenter.onLogoutButtonClick());
    }

    @Override
    public void showBalance(String balance) {
        balanceTextView.setText(balance);
    }

    @Override
    public void showTransactions(String transactions) {
        transactionsTextView.setText(transactions);
    }

    @Override
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void navigateToWallet(String username) {
        Intent walletIntent = new Intent(this, walletActivity.class);
        walletIntent.putExtra("username", username);
        startActivity(walletIntent);
    }

    @Override
    public void navigateToMoneyTransfer(String username) {
        Intent transferIntent = new Intent(this, MoneyTransferActivity.class);
        transferIntent.putExtra("username", username);
        startActivity(transferIntent);
    }

    @Override
    public void navigateToAutomaticTrading(String username) {
        Intent tradingIntent = new Intent(this, Automatic_Buy_Sell_Activity.class);
        tradingIntent.putExtra("username", username);
        startActivity(tradingIntent);
    }

    @Override
    public void navigateToStockList(String username) {
        Intent stockListIntent = new Intent(this, StockListActivity.class);
        stockListIntent.putExtra("username", username);
        startActivity(stockListIntent);
    }

    @Override
    public void navigateToStockQuantity(String username) {
        Intent stockQuantityIntent = new Intent(this, StockQuantityActivity.class);
        stockQuantityIntent.putExtra("username", username);
        startActivity(stockQuantityIntent);
    }

    @Override
    public void logout() {
        Intent logoutIntent = new Intent(this, SignInActivity.class);
        startActivity(logoutIntent);
        finish();
    }
}
