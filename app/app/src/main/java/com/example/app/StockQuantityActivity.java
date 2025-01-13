package com.example.app;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;
import java.util.List;

import com.example.app.domain.*;


public class StockQuantityActivity extends AppCompatActivity {

    private StockDatabaseHelper stockTransactionDatabaseHelper;
    private TextView resultsTextView;
    private String currentUsername;

    public investor currentinvestor;

    // Δημιουργία Map με διαθέσιμες μετοχές
    private final Map<String, Double> availableStocks = new HashMap<String, Double>() {{
        put("AAPL", 150.0);
        put("GOOGL", 2800.0);
        put("AMZN", 3400.0);
        put("MSFT", 299.0);
    }};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stock_quantity);

        resultsTextView = findViewById(R.id.tv_results);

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

        stockTransactionDatabaseHelper = new StockDatabaseHelper(this);

        displayStocksButton.setOnClickListener(v -> displayStocks());
        addStockButton.setOnClickListener(v -> selectStockToAdd());
        removeStockButton.setOnClickListener(v -> removeStockWithQuantity());
        displayTotalValueButton.setOnClickListener(v -> displayTotalValue());
        showBalanceButton.setOnClickListener(v -> showBalance());

        btnPortfolio.setOnClickListener(v -> {
            Intent intent = new Intent(StockQuantityActivity.this, PortfolioActivity.class);
            intent.putExtra("username", currentUsername);
            startActivity(intent);
        });
    }

    private void displayStocks() {
        Map<String, Integer> stockHoldings = stockTransactionDatabaseHelper.getUserStockHoldings(currentUsername);
        StringBuilder result = new StringBuilder("Current Stock Portfolio:\n");

        if (stockHoldings.isEmpty()) {
            result.append("No stocks available.");
        } else {
            for (Map.Entry<String, Integer> entry : stockHoldings.entrySet()) {
                result.append("Stock: ").append(entry.getKey())
                        .append(", Quantity: ").append(entry.getValue()).append("\n");
            }
        }
        resultsTextView.setText(result.toString());
    }

    private void selectStockToAdd() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Stock to Buy");

        String[] stockNames = availableStocks.keySet().toArray(new String[0]);
        builder.setItems(stockNames, (dialog, which) -> showBuyQuantityDialog(stockNames[which]));

        builder.show();
    }

    private void showBuyQuantityDialog(String stockName) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Quantity for " + stockName);

        final EditText quantityInput = new EditText(this);
        quantityInput.setInputType(InputType.TYPE_CLASS_NUMBER);
        builder.setView(quantityInput);

        builder.setPositiveButton("Buy", (dialog, which) -> {
            String quantityText = quantityInput.getText().toString().trim();
            if (!quantityText.isEmpty()) {
                int quantity = Integer.parseInt(quantityText);
                double price = availableStocks.get(stockName) * quantity;

                WalletDatabaseHelper walletHelper = new WalletDatabaseHelper(this);
                double currentBalance = walletHelper.getBalance(currentUsername);

                if (currentBalance >= price) {
                    currentinvestor = (investor) GeneralAccount.getAccount(currentUsername);
                    stockTransactionDatabaseHelper.addStockTransaction(currentUsername, stockName, "BUY", quantity, availableStocks.get(stockName));
                    walletHelper.withdraw(currentUsername, price);
                    updateStockList(stockName, quantity, "BUY");
                    currentinvestor.getWallet().setBalance(walletHelper.getBalance(currentUsername));
                    resultsTextView.setText("Bought " + quantity + " shares of " + stockName);
                } else {
                    resultsTextView.setText("Insufficient balance to buy " + stockName);
                }
            } else {
                resultsTextView.setText("Quantity is required to buy the stock.");
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }


    private void removeStockWithQuantity() {
        Map<String, Integer> stockHoldings = stockTransactionDatabaseHelper.getUserStockHoldings(currentUsername);

        if (stockHoldings.isEmpty()) {
            resultsTextView.setText("No stocks available to remove.");
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Stock to Remove");

        String[] stockNames = stockHoldings.keySet().toArray(new String[0]);
        builder.setItems(stockNames, (dialog, which) -> {
            String selectedStock = stockNames[which];
            showSellQuantityDialog(selectedStock);
        });

        builder.show();
    }

    private void showSellQuantityDialog(String stockName) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Quantity to Sell for " + stockName);

        final EditText quantityInput = new EditText(this);
        quantityInput.setInputType(InputType.TYPE_CLASS_NUMBER);
        builder.setView(quantityInput);

        builder.setPositiveButton("Sell", (dialog, which) -> {
            String quantityText = quantityInput.getText().toString().trim();
            if (!quantityText.isEmpty()) {
                int quantity = Integer.parseInt(quantityText);
                double price = availableStocks.get(stockName) * quantity;

                Map<String, Integer> stockHoldings = stockTransactionDatabaseHelper.getUserStockHoldings(currentUsername);
                if (stockHoldings.containsKey(stockName) && stockHoldings.get(stockName) >= quantity) {
                    currentinvestor = (investor) GeneralAccount.getAccount(currentUsername);
                    stockTransactionDatabaseHelper.addStockTransaction(currentUsername, stockName, "SELL", quantity, availableStocks.get(stockName));
                    WalletDatabaseHelper walletHelper = new WalletDatabaseHelper(this);
                    walletHelper.deposit(currentUsername, price);
                    updateStockList(stockName, quantity, "SELL");
                    currentinvestor.getWallet().setBalance(walletHelper.getBalance(currentUsername));
                    resultsTextView.setText("Sold " + quantity + " shares of " + stockName);
                } else {
                    resultsTextView.setText("Insufficient shares to sell.");
                }
            } else {
                resultsTextView.setText("Quantity is required to sell the stock.");
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }



    private void displayTotalValue() {
        currentinvestor = (investor) GeneralAccount.getAccount(currentUsername);
        Map<String, Integer> stockHoldings = stockTransactionDatabaseHelper.getUserStockHoldings(currentUsername);
        double totalValue = 0.0;

        for (Map.Entry<String, Integer> entry : stockHoldings.entrySet()) {
            String stockName = entry.getKey();
            int quantity = entry.getValue();
            double stockPrice = availableStocks.getOrDefault(stockName, 0.0);
            totalValue += quantity * stockPrice;
        }

        resultsTextView.setText("Total Portfolio Value: $" + totalValue);
    }

    private void showBalance() {
        currentinvestor = (investor) GeneralAccount.getAccount(currentUsername);
        double balance = currentinvestor.getWallet().getBalance();
        resultsTextView.setText("Current Balance: $" + balance);
    }

    private void updateStockList(String stockName, int quantity, String transactionType) {
        currentinvestor = (investor) GeneralAccount.getAccount(currentUsername);
        Stock stock = new Stock(stockName, availableStocks.get(stockName));
        Transaction transaction = new Transaction(transactionType, stock ,quantity);

        if (transactionType.equals("BUY")) {
            currentinvestor.getStockQuantity().addStock(transaction);
        } else if (transactionType.equals("SELL")) {
            currentinvestor.getStockQuantity().removeStock(transaction);
        }
    }

}
