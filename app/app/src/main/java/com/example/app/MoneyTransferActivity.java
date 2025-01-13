package com.example.app;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.app.domain.Broker;
import com.example.app.domain.GeneralAccount;
import com.example.app.domain.MoneyTransfer;
import com.example.app.domain.investor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.app.domain.Broker;
import com.example.app.domain.GeneralAccount;
import com.example.app.domain.investor;
import com.example.app.domain.MoneyTransfer;
import java.util.List;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.app.domain.Broker;
import com.example.app.domain.GeneralAccount;
import com.example.app.domain.investor;
import com.example.app.domain.MoneyTransfer;
import java.util.List;

public class MoneyTransferActivity extends AppCompatActivity implements MoneyTransferView {
    private TextView senderBalanceTextView;
    private Spinner accountSpinner;
    private EditText transferAmountEditText;
    private Button transferButton;
    private Button backButton;
    private MoneyTransferPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stock_transfer);

        senderBalanceTextView = findViewById(R.id.receiverBalanceTextView);
        accountSpinner = findViewById(R.id.accountSpinner);
        transferAmountEditText = findViewById(R.id.transferAmountEditText);
        transferButton = findViewById(R.id.transferButton);
        backButton = findViewById(R.id.backButton);

        WalletDatabaseHelper walletDatabaseHelper = new WalletDatabaseHelper(this);
        DatabaseHelper databaseHelper = new DatabaseHelper(this);

        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            Toast.makeText(this, "Username not provided.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        GeneralAccount currentAccount = databaseHelper.getAccount(username);
        if (currentAccount == null) {
            Toast.makeText(this, "Account not found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        presenter = new MoneyTransferPresenter(this, walletDatabaseHelper, databaseHelper, currentAccount);

        presenter.loadBalance();
        presenter.loadAccounts();

        transferButton.setOnClickListener(v -> {
            try {
                String selectedAccountUsername = accountSpinner.getSelectedItem().toString();
                double amountToTransfer = Double.parseDouble(transferAmountEditText.getText().toString().trim());
                presenter.handleTransfer(selectedAccountUsername, amountToTransfer);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid amount entered.", Toast.LENGTH_SHORT).show();
            }
        });

        backButton.setOnClickListener(v -> finish());
    }

    @Override
    public void showBalance(String balance) {
        senderBalanceTextView.setText(balance);
    }

    @Override
    public void showAccounts(List<String> accounts) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, accounts);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        accountSpinner.setAdapter(adapter);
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


