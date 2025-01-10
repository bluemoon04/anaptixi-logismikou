package com.example.app;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.app.domain.Stock;

import java.util.List;

public class StockListActivity extends AppCompatActivity {

    private static final String TAG = "StockListActivity";

    private RecyclerView recyclerViewStocks;
    private StockAdapter stockAdapter;
    private StockDatabaseHelper stockDatabaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stock_list);

        // Initialize RecyclerView
        recyclerViewStocks = findViewById(R.id.recyclerViewStocks);
        recyclerViewStocks.setLayoutManager(new LinearLayoutManager(this));

        // Initialize database helper
        StockDatabaseHelper stockDatabaseHelper = new StockDatabaseHelper(this);
        stockDatabaseHelper.copyDatabaseFromAssets();

        // Fetch all stocks from the database
        List<Stock> stocks = stockDatabaseHelper.getAllStocks();
        if (stocks == null || stocks.isEmpty()) {
            Log.w(TAG, "No stocks found in the database");
            Toast.makeText(this, "No stocks available", Toast.LENGTH_SHORT).show();
        } else {
            Log.d("StockListActivity", "Stocks loaded: " + stocks.size());
        }

        // Initialize StockAdapter
        stockAdapter = new StockAdapter(stocks, new StockAdapter.OnStockClickListener() {
            @Override
            public void onStockClick(Stock stock) {
                // Handle stock selection
                if (stock == null) {
                    Toast.makeText(StockListActivity.this, "Invalid stock data", Toast.LENGTH_SHORT).show();
                    return;
                }

                Log.d(TAG, "Selected stock: " + stock.getName() + ", Price: " + stock.getPrice());

                // Start PortfolioActivity and pass selected stock details
                Intent intent = new Intent(StockListActivity.this, PortfolioActivity.class);
                intent.putExtra("stockName", stock.getName());
                intent.putExtra("stockPrice", stock.getPrice());
                startActivity(intent);
            }
        });

        // Set the adapter to RecyclerView
        recyclerViewStocks.setAdapter(stockAdapter);
    }
}
