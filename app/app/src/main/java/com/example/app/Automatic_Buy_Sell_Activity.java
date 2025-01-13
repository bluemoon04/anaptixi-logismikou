package com.example.app;



import androidx.appcompat.app.AppCompatActivity;

import com.example.app.domain.AutomaticBuySell;
import com.example.app.domain.Stock;
import com.example.app.domain.investor;
import com.example.app.StockDatabaseHelper;
import com.example.app.domain.GeneralAccount;

import java.util.List;

import android.content.Intent;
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

public class Automatic_Buy_Sell_Activity extends AppCompatActivity implements AutomaticBuySellView {

    private EditText edtBuyLimit, edtLimitAmount, edtTakeProfit, edtStopLoss;
    private Spinner stockSpinner;
    private Button btnStart;
    private AutomaticBuySellPresenter presenter;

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

        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            Toast.makeText(this, "Username is missing.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        investor currentInvestor = (investor) GeneralAccount.getAccount(username);
        if (currentInvestor == null) {
            Toast.makeText(this, "Investor not found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        StockDatabaseHelper stockDatabaseHelper = new StockDatabaseHelper(this);
        presenter = new AutomaticBuySellPresenter(this, stockDatabaseHelper, currentInvestor);

        presenter.loadStockData();

        btnStart.setOnClickListener(v -> {
            try {
                double buyLimit = Double.parseDouble(edtBuyLimit.getText().toString());
                int limitAmount = Integer.parseInt(edtLimitAmount.getText().toString());
                double takeProfit = Double.parseDouble(edtTakeProfit.getText().toString());
                double stopLoss = Double.parseDouble(edtStopLoss.getText().toString());

                Stock selectedStock = (Stock) stockSpinner.getSelectedItem();
                presenter.startAutomaticTrading(buyLimit, limitAmount, takeProfit, stopLoss, selectedStock);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Please fill all fields correctly.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void showStockData(List<Stock> stocks) {
        ArrayAdapter<Stock> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, stocks);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        stockSpinner.setAdapter(adapter);
    }

    @Override
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void showSuccess(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}

