package com.example.app;



import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.app.domain.Broker;
import com.example.app.domain.GeneralAccount;
import com.example.app.domain.investor;

public class walletActivity extends AppCompatActivity implements WalletView {
    private EditText amountEditText;
    private TextView balanceTextView;
    private WalletPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wallet);

        amountEditText = findViewById(R.id.amountEditText);
        balanceTextView = findViewById(R.id.balanceTextView);
        Button btnPortfolio = findViewById(R.id.btn_portofolio);
        Button depositButton = findViewById(R.id.depositButton);
        Button withdrawButton = findViewById(R.id.withdrawButton);

        WalletDatabaseHelper walletDatabaseHelper = new WalletDatabaseHelper(this);
        String username = getIntent().getStringExtra("username");
        GeneralAccount currentAccount = GeneralAccount.getAccount(username);

        if (currentAccount == null) {
            Toast.makeText(this, "Account not found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        presenter = new WalletPresenter(this, walletDatabaseHelper, currentAccount);
        presenter.loadBalance();

        depositButton.setOnClickListener(v -> {
            try {
                double amount = Double.parseDouble(amountEditText.getText().toString());
                presenter.handleDeposit(amount);
            } catch (NumberFormatException e) {
                showError("Invalid amount entered.");
            }
        });

        withdrawButton.setOnClickListener(v -> {
            try {
                double amount = Double.parseDouble(amountEditText.getText().toString());
                presenter.handleWithdraw(amount);
            } catch (NumberFormatException e) {
                showError("Invalid amount entered.");
            }
        });

        btnPortfolio.setOnClickListener(v -> presenter.navigateToPortfolio());
    }

    @Override
    public void showBalance(String balance) {
        balanceTextView.setText(balance);
    }

    @Override
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void showSuccess(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void navigateToPortfolio(String username, boolean isBroker) {
        Intent intent;
        if (isBroker) {
            intent = new Intent(this, BrokerPortfolioActivity.class);
        } else {
            intent = new Intent(this, PortfolioActivity.class);
        }
        intent.putExtra("username", username);
        startActivity(intent);
    }
}
