package com.example.app;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class StockQuantityActivity extends AppCompatActivity {

    private TransactionDatabaseHelper transactionDatabaseHelper;
    private TextView resultsTextView;
    private Button btnPortofolio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stock_quantity);

        transactionDatabaseHelper = new TransactionDatabaseHelper(this);
        resultsTextView = findViewById(R.id.tv_results);

        Button displayStocksButton = findViewById(R.id.btn_display_stocks);
        Button addStockButton = findViewById(R.id.btn_add_stock);
        Button removeStockButton = findViewById(R.id.btn_remove_stock);
        Button displayTotalValueButton = findViewById(R.id.btn_display_total_value);
        btnPortofolio = findViewById(R.id.btn_portofolio);

        String username = getIntent().getStringExtra("username");

        displayStocksButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayStocks(username);
            }
        });

        addStockButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addSampleStock(username);
            }
        });

        removeStockButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                removeSampleStock(username);
            }
        });

        displayTotalValueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayTotalValue(username);
            }
        });

        btnPortofolio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StockQuantityActivity.this, PortfolioActivity.class);
                intent.putExtra("username", username);
                startActivity(intent);
            }
        });
    }

    private void displayStocks(String username) {
        Cursor cursor = transactionDatabaseHelper.getUserStocks(username);
        StringBuilder result = new StringBuilder("User's Stock Portfolio:\n");

        if (cursor.moveToFirst()) {
            do {
                String stockName = cursor.getString(0);
                String transactionType = cursor.getString(1);
                int quantity = cursor.getInt(2);
                result.append("Stock: ").append(stockName)
                        .append(", Transaction: ").append(transactionType)
                        .append(", Quantity: ").append(quantity).append("\n");
            } while (cursor.moveToNext());
        }
        cursor.close();

        resultsTextView.setText(result.toString());
    }

    private void addSampleStock(String username) {
        transactionDatabaseHelper.addTransaction(username, "AAPL", "BUY", 10);
        resultsTextView.setText("Added 10 shares of AAPL for user: " + username);
    }

    private void removeSampleStock(String username) {
        transactionDatabaseHelper.addTransaction(username, "AAPL", "SELL", 5);
        resultsTextView.setText("Removed 5 shares of AAPL for user: " + username);
    }

    private void displayTotalValue(String username) {
        Cursor cursor = transactionDatabaseHelper.getUserStocks(username);
        double totalValue = 0.0;

        if (cursor.moveToFirst()) {
            do {
                String transactionType = cursor.getString(1);
                int quantity = cursor.getInt(2);
                double stockPrice = getStockPrice(cursor.getString(0));

                if ("BUY".equals(transactionType)) {
                    totalValue += stockPrice * quantity;
                } else if ("SELL".equals(transactionType)) {
                    totalValue -= stockPrice * quantity;
                }
            } while (cursor.moveToNext());
        }
        cursor.close();

        resultsTextView.setText("Total Portfolio Value for user " + username + ": " + totalValue);
    }

    private double getStockPrice(String stockName) {
        switch (stockName) {
            case "AAPL":
                return 150.0;
            case "GOOGL":
                return 2800.0;
            default:
                return 100.0;
        }
    }
}
