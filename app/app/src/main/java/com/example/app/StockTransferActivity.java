package com.example.app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.app.domain.Broker;
import com.example.app.domain.StockTransfer;
import com.example.app.domain.investor;

public class StockTransferActivity extends AppCompatActivity {

    private TextView senderBalanceTextView;
    private TextView receiverBalanceTextView;
    private EditText transferAmountEditText;
    private Button transferButton;
    private Button backToWalletButton;

    private investor currentInvestor; // assume currentInvestor is initialized somewhere
    private Broker currentBroker; // assume currentBroker is initialized somewhere

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stock_transfer);

        // Initialize views
        senderBalanceTextView = findViewById(R.id.senderBalanceTextView);
        receiverBalanceTextView = findViewById(R.id.receiverBalanceTextView);
        transferAmountEditText = findViewById(R.id.transferAmountEditText);
        transferButton = findViewById(R.id.transferButton);
        backToWalletButton = findViewById(R.id.backToWalletButton);

        // Display current balances
        updateBalances();

        // Transfer Button click listener
        transferButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double amountToTransfer = Double.parseDouble(transferAmountEditText.getText().toString());

                if (amountToTransfer <= 0) {
                    Toast.makeText(StockTransferActivity.this, "Please enter a valid amount", Toast.LENGTH_SHORT).show();
                    return;
                }

                StockTransfer stockTransfer = new StockTransfer(currentInvestor, currentBroker, amountToTransfer);
                stockTransfer.executeTransfer(); // Execute the transfer

                updateBalances(); // Update balances after transfer
            }
        });

        // Back to Wallet Button click listener
        backToWalletButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate back to Wallet Activity
                finish();
            }
        });
    }

    private void updateBalances() {
        // Update sender and receiver balance text views
        senderBalanceTextView.setText("Sender Balance: $" + currentInvestor.getWallet().getBalance());
        receiverBalanceTextView.setText("Receiver Balance: $" + currentBroker.getWallet().getBalance());
    }
}