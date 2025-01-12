package com.example.app;

import com.example.app.domain.GeneralAccount;
import com.example.app.domain.Stock;
import com.example.app.domain.StockQuantity;
import com.example.app.domain.investor;
import com.example.app.domain.Transaction;
import com.example.app.StockDatabaseHelper;
import com.example.app.StockAdapter;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.text.InputType;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.*;

public class StockQuantityActivity extends AppCompatActivity {

    public investor currentinvestor;

    private StockAdapter stockAdapter;
    private StockDatabaseHelper stockDatabaseHelper;
    private TextView resultsTextView;

    private WalletDatabaseHelper walletDatabaseHelper;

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
        Button btn_portofolio= findViewById(R.id.btn_portofolio);
        walletDatabaseHelper = new WalletDatabaseHelper(this);

        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            Toast.makeText(this, "Username is missing.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        currentinvestor = (investor) GeneralAccount.getAccount(username);
        if (currentinvestor == null) {
            Toast.makeText(this, "Investor not found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        stockDatabaseHelper = new StockDatabaseHelper(this);

        displayStocksButton.setOnClickListener(v -> displayStocks());
        addStockButton.setOnClickListener(v -> addStockWithQuantity());
        removeStockButton.setOnClickListener(v -> removeStockWithQuantity());
        displayTotalValueButton.setOnClickListener(v -> displayTotalValue());
        showBalanceButton.setOnClickListener(v -> showBalance());

        btn_portofolio.setOnClickListener(v -> {
            Intent intent = new Intent(StockQuantityActivity.this, PortfolioActivity.class);
            intent.putExtra("username", currentinvestor.getUsername());
            startActivity(intent);
        });


    }
    private void displayStocks() {
        StringBuilder result = new StringBuilder("Current Stock Portfolio:\n");
        for (Map.Entry<Stock, Integer> entry : currentinvestor.getStockQuantity().getStocks().entrySet()) {
            result.append("Stock: ").append(entry.getKey().getName())
                    .append(", Quantity: ").append(entry.getValue()).append("\n");
        }
        resultsTextView.setText(result.toString());
    }

    private void addStockWithQuantity() {
        List<Stock> stocks = stockDatabaseHelper.getAllStocks();

        if (stocks.isEmpty()) {
            resultsTextView.setText("No stocks available to add.");
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Stock to Buy");

        String[] stockNames = new String[stocks.size()];
        for (int i = 0; i < stocks.size(); i++) {
            stockNames[i] = stocks.get(i).getName();
        }

        builder.setItems(stockNames, (dialog, which) -> {
            Stock selectedStock = stocks.get(which);
            showBuyQuantityDialog(selectedStock);
        });

        builder.show();
    }

    private void showBuyQuantityDialog(Stock stock) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Quantity for " + stock.getName());

        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_NUMBER);
        builder.setView(input);

        builder.setPositiveButton("Buy", (dialog, which) -> {
            String quantityText = input.getText().toString();
            if (!quantityText.isEmpty()) {
                int quantity = Integer.parseInt(quantityText);
                Transaction transaction = new Transaction("BUY", stock, quantity);
                double totalCost = stock.getPrice() * quantity;

                double balance = walletDatabaseHelper.getBalance(currentinvestor.getUsername());
                if (totalCost <= balance) {
                    walletDatabaseHelper.withdraw(currentinvestor.getUsername(), totalCost);
                    currentinvestor.getWallet().withdraw(totalCost);
                }
                currentinvestor.executeTransaction(transaction);

                resultsTextView.setText("Bought " + quantity + " shares of " + stock.getName());
            } else {
                resultsTextView.setText("Quantity is required to buy the stock.");
            }
        });



        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void removeStockWithQuantity() {
        Map<Stock, Integer> stocks = currentinvestor.getStockQuantity().getStocks();

        if (stocks.isEmpty()) {
            resultsTextView.setText("No stocks available to remove.");
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Stock to Remove");

        String[] stockNames = new String[stocks.size()];
        int i = 0;

        for (Stock stock : stocks.keySet()) {
            stockNames[i] = stock.getName();
            i++;
        }

        builder.setItems(stockNames, (dialog, which) -> {
            List<Stock> stockList = new ArrayList<>(stocks.keySet());
            Stock selectedStock = stockList.get(which);
            showSellQuantityDialog(selectedStock);
        });

        builder.show();
    }

    private void showSellQuantityDialog(Stock stock) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Quantity to Sell for " + stock.getName());

        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_NUMBER);
        builder.setView(input);

        builder.setPositiveButton("Sell", (dialog, which) -> {
            String quantityText = input.getText().toString();
            if (!quantityText.isEmpty()) {
                int quantity = Integer.parseInt(quantityText);
                Transaction transaction = new Transaction("SELL", stock, quantity);
                currentinvestor.executeTransaction(transaction);
                resultsTextView.setText("Sold " + quantity + " shares of " + stock.getName());
            } else {
                resultsTextView.setText("Quantity is required to sell the stock.");
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void displayTotalValue() {
        double totalValue = currentinvestor.getStockQuantity().getTotalValue();
        resultsTextView.setText("Total Portfolio Value: $" + totalValue);
    }

    private void showBalance() {
        double balance = currentinvestor.getWallet().getBalance();
        resultsTextView.setText("Current Balance: $" + balance);
    }

}