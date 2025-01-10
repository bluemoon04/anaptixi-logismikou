package com.example.app;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.app.domain.AutomaticBuySell;
import com.example.app.domain.Stock;
import com.example.app.domain.investor;
import com.example.app.StockDatabaseHelper;
import com.example.app.domain.GeneralAccount;

import java.util.List;

public class Automatic_Buy_Sell_Activity extends AppCompatActivity {

    private EditText edtBuyLimit, edtLimitAmount, edtTakeProfit, edtStopLoss;
    private Spinner stockSpinner;
    private Button btnStart;
    private StockDatabaseHelper stockDatabaseHelper;
    private investor currentInvestor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_automatic_buy_sell);

        edtBuyLimit = findViewById(R.id.edtBuyLimit);
        edtLimitAmount = findViewById(R.id.edtLimitAmount);
        edtTakeProfit = findViewById(R.id.edtTakeProfit);
        edtStopLoss = findViewById(R.id.edtStopLoss);
        stockSpinner = findViewById(R.id.stockSpinner);
        btnStart = findViewById(R.id.btnStart);

        // Retrieve username from Intent
        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            Toast.makeText(this, "Username is missing.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Find the investor using the username
        currentInvestor = (investor) GeneralAccount.getAccount(username);
        if (currentInvestor == null) {
            Toast.makeText(this, "Investor not found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Initialize database helper
        stockDatabaseHelper = new StockDatabaseHelper(this);
        loadStockData();

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startAutomaticTrading();
            }
        });
    }

    private void loadStockData() {
        stockDatabaseHelper.copyDatabaseFromAssets(); // Ensure database is initialized
        List<Stock> stocks = stockDatabaseHelper.getAllStocks();

        if (stocks.isEmpty()) {
            Toast.makeText(this, "No stocks available.", Toast.LENGTH_SHORT).show();
            return;
        }

        ArrayAdapter<Stock> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, stocks);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        stockSpinner.setAdapter(adapter);
    }

    private void startAutomaticTrading() {
        try {
            double buyLimit = Double.parseDouble(edtBuyLimit.getText().toString());
            int limitAmount = Integer.parseInt(edtLimitAmount.getText().toString());
            double takeProfit = Double.parseDouble(edtTakeProfit.getText().toString());
            double stopLoss = Double.parseDouble(edtStopLoss.getText().toString());

            Stock selectedStock = (Stock) stockSpinner.getSelectedItem();
            if (selectedStock == null) {
                Toast.makeText(this, "Please select a stock.", Toast.LENGTH_SHORT).show();
                return;
            }

            AutomaticBuySell autoTrader = new AutomaticBuySell(buyLimit, limitAmount, takeProfit, stopLoss, selectedStock, currentInvestor);
            autoTrader.evaluateAndExecute();

            Toast.makeText(this, "Automatic trading started for: " + selectedStock.getName(), Toast.LENGTH_SHORT).show();
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please fill all fields correctly.", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "An error occurred: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
