package com.example.app;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Map;

public class StockQuantityActivity extends AppCompatActivity implements StockQuantityView {
    private StockQuantityPresenter presenter;
    private TextView resultsTextView;
    private TextView balanceTextView;
    private TextView totalValueTextView;
    private String currentUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stock_quantity);

        resultsTextView = findViewById(R.id.tv_results);
        balanceTextView = findViewById(R.id.tv_results);
        totalValueTextView = findViewById(R.id.tv_results);
        Button displayStocksButton = findViewById(R.id.btn_display_stocks);
        Button addStockButton = findViewById(R.id.btn_add_stock);
        Button removeStockButton = findViewById(R.id.btn_remove_stock);
        Button displayTotalValueButton = findViewById(R.id.btn_display_total_value);
        Button showBalanceButton = findViewById(R.id.btn_show_balance);
        Button btnPortfolio = findViewById(R.id.btn_portofolio);

        currentUsername = getIntent().getStringExtra("username");
        if (currentUsername == null || currentUsername.isEmpty()) {
            Toast.makeText(this, "Username is missing.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        StockDatabaseHelper stockDatabaseHelper = new StockDatabaseHelper(this);
        WalletDatabaseHelper walletDatabaseHelper = new WalletDatabaseHelper(this);
        presenter = new StockQuantityPresenter(this, stockDatabaseHelper, walletDatabaseHelper);

        displayStocksButton.setOnClickListener(v -> presenter.loadStocks(currentUsername));
        addStockButton.setOnClickListener(v -> showStockDialog("BUY"));
        removeStockButton.setOnClickListener(v -> presenter.loadAvailableStocksToRemove(currentUsername));
        showBalanceButton.setOnClickListener(v -> presenter.loadBalance(currentUsername));
        displayTotalValueButton.setOnClickListener(v -> presenter.loadTotalValue(currentUsername));
        btnPortfolio.setOnClickListener(v -> presenter.navigateToPortfolio(currentUsername));
    }

    @Override
    public void showStocks(String stocks) {
        resultsTextView.setText(stocks);
    }

    @Override
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void showSuccess(String message) {
        resultsTextView.setText(message);
    }

    @Override
    public void showBalance(String balance) {
        balanceTextView.setText(balance);
    }

    @Override
    public void showTotalValue(String totalValue) {
        totalValueTextView.setText(totalValue);
    }

    @Override
    public void navigateToPortfolio(String username) {
        Intent intent = new Intent(this, PortfolioActivity.class);
        intent.putExtra("username", username);
        startActivity(intent);
    }

    @Override
    public void showAvailableStocksToRemove(String[] stockNames) {
        if (stockNames.length == 0) {
            showError("No stocks available to remove.");
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Stock to Remove");
        builder.setItems(stockNames, (dialog, which) -> showQuantityDialog(stockNames[which], "SELL"));
        builder.show();
    }

    private void showStockDialog(String actionType) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Stock");
        String[] stockNames = {"AAPL", "GOOGL", "AMZN", "MSFT"};
        builder.setItems(stockNames, (dialog, which) -> showQuantityDialog(stockNames[which], actionType));
        builder.show();
    }

    private void showQuantityDialog(String stockName, String actionType) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Quantity for " + stockName);
        final EditText quantityInput = new EditText(this);
        quantityInput.setInputType(InputType.TYPE_CLASS_NUMBER);
        builder.setView(quantityInput);

        builder.setPositiveButton(actionType, (dialog, which) -> {
            String quantityText = quantityInput.getText().toString().trim();
            if (!quantityText.isEmpty()) {
                int quantity = Integer.parseInt(quantityText);
                double price = getStockPrice(stockName);

                if (actionType.equals("BUY")) {
                    presenter.handleBuyStock(currentUsername, stockName, quantity, price);
                } else {
                    presenter.handleSellStock(currentUsername, stockName, quantity, price);
                }
            } else {
                showError("Quantity is required.");
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private double getStockPrice(String stockName) {
        Map<String, Double> availableStocks = Map.of(
                "AAPL", 150.0,
                "GOOGL", 2800.0,
                "AMZN", 3400.0,
                "MSFT", 299.0
        );
        return availableStocks.getOrDefault(stockName, 0.0);
    }
}
