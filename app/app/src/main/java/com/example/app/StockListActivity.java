package com.example.app;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.app.domain.Stock;

import java.util.ArrayList;
import java.util.List;

public class StockListActivity extends AppCompatActivity {

    private RecyclerView recyclerViewStocks;
    private StockAdapter stockAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stock_list);

        // Initialize RecyclerView
        recyclerViewStocks = findViewById(R.id.recyclerViewStocks);
        recyclerViewStocks.setLayoutManager(new LinearLayoutManager(this));

        // Load static list of stocks
        List<Stock> stockList = getAllAvailableStocks();

        // Initialize StockAdapter
        stockAdapter = new StockAdapter(stockList, stock -> {
            // Handle stock click event if needed
        });

        // Set the adapter to RecyclerView
        recyclerViewStocks.setAdapter(stockAdapter);
    }

    private List<Stock> getAllAvailableStocks() {
        List<Stock> availableStocks = new ArrayList<>();
        availableStocks.add(new Stock("AAPL", 150.0));
        availableStocks.add(new Stock("GOOGL", 2800.0));
        availableStocks.add(new Stock("AMZN", 3400.0));
        availableStocks.add(new Stock("MSFT", 299.0));
        return availableStocks;
    }
}
