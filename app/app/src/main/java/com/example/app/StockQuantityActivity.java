package com.example.app;

import com.example.app.domain.Stock;
import com.example.app.domain.StockQuantity;
import com.example.app.domain.Transaction;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.*;

public class StockQuantityActivity extends AppCompatActivity {

    private StockQuantity stockQuantity;
    private TextView resultsTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stock_quantity);

        stockQuantity = new StockQuantity();
        resultsTextView = findViewById(R.id.tv_results);

        Button displayStocksButton = findViewById(R.id.btn_display_stocks);
        Button addStockButton = findViewById(R.id.btn_add_stock);
        Button removeStockButton = findViewById(R.id.btn_remove_stock);
        Button displayTotalValueButton = findViewById(R.id.btn_display_total_value);

        displayStocksButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayStocks();
            }
        });

        addStockButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addSampleStock();
            }
        });

        removeStockButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                removeSampleStock();
            }
        });

        displayTotalValueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayTotalValue();
            }
        });
    }

    private void displayStocks() {
        StringBuilder result = new StringBuilder("Current Stock Portfolio:\n");
        for (Map.Entry<Stock, Integer> entry : stockQuantity.getStocks().entrySet()) {
            result.append("Stock: ").append(entry.getKey().getName())
                    .append(", Quantity: ").append(entry.getValue()).append("\n");
        }
        resultsTextView.setText(result.toString());
    }

    private void addSampleStock() {
        Stock sampleStock = new Stock("AAPL", 150.0);
        Transaction sampleTransaction = new Transaction("BUY", sampleStock, 10);
        stockQuantity.addStock(sampleTransaction);
        resultsTextView.setText("Added 10 shares of AAPL.");
    }

    private void removeSampleStock() {
        Stock sampleStock = new Stock("AAPL", 150.0);
        Transaction sampleTransaction = new Transaction("SELL", sampleStock, 5);
        boolean success = stockQuantity.removeStock(sampleTransaction);
        if (success) {
            resultsTextView.setText("Removed 5 shares of AAPL.");
        } else {
            resultsTextView.setText("Failed to remove shares.");
        }
    }

    private void displayTotalValue() {
        double totalValue = stockQuantity.getTotalValue();
        resultsTextView.setText("Total Portfolio Value: " + totalValue);
    }
}
