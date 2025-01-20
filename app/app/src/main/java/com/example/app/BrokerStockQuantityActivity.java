package com.example.app;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.app.domain.Broker;
import com.example.app.domain.BrokerTransaction;
import com.example.app.domain.GeneralAccount;
import com.example.app.domain.Stock;
import com.example.app.domain.investor;

import java.util.HashMap;
import java.util.Map;

public class BrokerStockQuantityActivity extends AppCompatActivity {

    private TextView resultsTextView;
    private Broker currentBroker;
    private String currentUsername;
    private StockDatabaseHelper stockDatabaseHelper;
    private WalletDatabaseHelper walletDatabaseHelper;
    private Button btn_display_broker_stocks;

    // Available stocks (replace with dynamic retrieval if needed)
    private final Map<String, Double> availableStocks = new HashMap<String, Double>() {{
        put("AAPL", 150.0);
        put("GOOGL", 2800.0);
        put("AMZN", 3400.0);
        put("MSFT", 299.0);
    }};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_broker_stock_quantity);

        resultsTextView = findViewById(R.id.tv_results);

        Button displayStocksButton = findViewById(R.id.btn_display_stocks);
        Button addStockButton = findViewById(R.id.btn_add_stock);
        Button removeStockButton = findViewById(R.id.btn_remove_stock);
        Button displayTotalValueButton = findViewById(R.id.btn_display_total_value);
        Button showBalanceButton = findViewById(R.id.btn_show_balance);
        Button btnDisplayBrokerStocks = findViewById(R.id.btn_display_broker_stocks);

        walletDatabaseHelper = new WalletDatabaseHelper(this);

        stockDatabaseHelper = new StockDatabaseHelper(this);

        currentUsername = getIntent().getStringExtra("username");
        if (currentUsername == null || currentUsername.isEmpty()) {
            Toast.makeText(this, "Username is missing.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        currentBroker = (Broker) GeneralAccount.getAccount(currentUsername);
        if (currentBroker == null) {
            Toast.makeText(this, "Broker account not found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        displayStocksButton.setOnClickListener(v -> displayStocks());
        addStockButton.setOnClickListener(v -> selectInvestorForTrade("BUY"));
        removeStockButton.setOnClickListener(v -> selectInvestorForTrade("SELL"));
        displayTotalValueButton.setOnClickListener(v -> displayTotalValue());
        showBalanceButton.setOnClickListener(v -> showBalance());
        btnDisplayBrokerStocks.setOnClickListener(v -> displayBrokerStocks(currentUsername));
    }

    private void displayStocks() {
        StringBuilder result = new StringBuilder("Client Investments:\n");

        Map<investor, Double> investments = currentBroker.getInvestments();
        if (investments.isEmpty()) {
            result.append("No investments to display.");
        } else {
            for (Map.Entry<investor, Double> entry : investments.entrySet()) {
                String clientUsername = entry.getKey().getUsername();
                double investmentAmount = entry.getValue();

                result.append("Client: ").append(clientUsername)
                        .append(", Investment: $").append(investmentAmount).append("\n");
            }
        }

        resultsTextView.setText(result.toString());
    }

    private void selectInvestorForTrade(String transactionType) {
        Map<investor, Double> investments = currentBroker.getInvestments();
        if (investments.isEmpty()) {
            Toast.makeText(this, "No clients available for transactions.", Toast.LENGTH_SHORT).show();
            return;
        }

        String[] clientNames = investments.keySet().stream()
                .map(investor::getUsername)
                .toArray(String[]::new);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Client for " + transactionType);
        builder.setItems(clientNames, (dialog, which) -> {
            String selectedClientUsername = clientNames[which];
            if (transactionType.equals("BUY")) {
                performBuyTrade(selectedClientUsername);
            } else if (transactionType.equals("SELL")) {
                performSellTrade(selectedClientUsername);
            }
        });

        builder.show();
    }

    private void performBuyTrade(String clientUsername) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Stock to Buy");

        String[] stockNames = availableStocks.keySet().toArray(new String[0]);
        builder.setItems(stockNames, (dialog, which) -> {
            String selectedStock = stockNames[which];
            showQuantityDialog("BUY", selectedStock, clientUsername);
        });

        builder.show();
    }

    private void showQuantityDialog(String transactionType, String stockName, String clientUsername) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Quantity for " + stockName);

        final EditText quantityInput = new EditText(this);
        quantityInput.setInputType(InputType.TYPE_CLASS_NUMBER);
        builder.setView(quantityInput);

        builder.setPositiveButton(transactionType, (dialog, which) -> {
            String quantityText = quantityInput.getText().toString().trim();
            if (!quantityText.isEmpty()) {
                int quantity = Integer.parseInt(quantityText);
                double stockPrice = availableStocks.get(stockName);
                double totalPrice = stockPrice * quantity;
                Double balance = walletDatabaseHelper.getBalance(currentUsername);
                currentBroker.getWallet().setBalance(balance);
                if (transactionType.equals("BUY") && currentBroker.getWallet().getBalance() >= totalPrice) {
                    // Broker buys the stock for their portfoli
                    stockDatabaseHelper.addStockTransaction(currentUsername, stockName, "BUY", quantity, stockPrice);

                    // Update the client's investment
                    investor client = currentBroker.getClientByUsername(clientUsername);
                    balance = walletDatabaseHelper.getBalance(currentUsername);
                    currentBroker.getWallet().setBalance(balance);
                    if (client == null) {
                        Log.e("BrokerActivity", "Client is null for username: " + clientUsername);
                        Toast.makeText(this, "Client not found.", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (client != null) {
                        double newInvestment = currentBroker.getInvestments().get(client) - totalPrice;
                        currentBroker.getInvestments().put(client, newInvestment);

                        // Log the transaction
                        BrokerTransaction brokerTransaction = new BrokerTransaction("BUY", new Stock(stockName, stockPrice), quantity, client.getId());
                        currentBroker.executeTransaction(brokerTransaction);
                        walletDatabaseHelper.withdraw(currentUsername,quantity*stockPrice);
                        stockDatabaseHelper.addStockTransaction(currentUsername,stockName,"BUY",quantity,stockPrice);
                        Toast.makeText(this, "Bought " + quantity + " shares of " + stockName + " for client: " + clientUsername, Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(this, "Insufficient funds to complete transaction.", Toast.LENGTH_SHORT).show();
                }

                displayStocks();
            } else {
                Toast.makeText(this, "Quantity is required.", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void performSellTrade(String clientUsername) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Stock to Sell");

        // Ανάκτηση μετοχών από τη βάση δεδομένων
        Map<String, Integer> userStocks = stockDatabaseHelper.getUserStockHoldings(currentUsername);

        if (userStocks.isEmpty()) {
            Toast.makeText(this, "No stocks available to sell.", Toast.LENGTH_SHORT).show();
            return;
        }

        String[] stockNames = userStocks.keySet().toArray(new String[0]);
        builder.setItems(stockNames, (dialog, which) -> {
            String selectedStock = stockNames[which];

            // Έλεγχος ποσότητας που είναι διαθέσιμη
            int availableQuantity = userStocks.getOrDefault(selectedStock, 0);
            if (availableQuantity <= 0) {
                Toast.makeText(this, "No available shares to sell for " + selectedStock, Toast.LENGTH_SHORT).show();
                return;
            }

            showSellQuantityDialog(selectedStock, clientUsername, availableQuantity);
        });

        builder.show();
    }

    private void showSellQuantityDialog(String stockName, String clientUsername, int availableQuantity) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Quantity to Sell for " + stockName + " (Available: " + availableQuantity + ")");

        final EditText quantityInput = new EditText(this);
        quantityInput.setInputType(InputType.TYPE_CLASS_NUMBER);
        builder.setView(quantityInput);

        builder.setPositiveButton("SELL", (dialog, which) -> {
            String quantityText = quantityInput.getText().toString().trim();
            if (!quantityText.isEmpty()) {
                int sellQuantity = Integer.parseInt(quantityText);

                if (sellQuantity > availableQuantity) {
                    Toast.makeText(this, "Not enough shares available to sell.", Toast.LENGTH_SHORT).show();
                    return;
                }

                double stockPrice = availableStocks.getOrDefault(stockName, 0.0);
                double totalRevenue = stockPrice * sellQuantity;

                // Επικαιροποίηση μετοχών στη βάση δεδομένων
                stockDatabaseHelper.addStockTransaction(currentUsername, stockName, "SELL", sellQuantity, stockPrice);

                // Προσθήκη των χρημάτων στο πορτοφόλι
                walletDatabaseHelper.deposit(currentUsername, totalRevenue);

                // Ενημέρωση της επένδυσης του πελάτη
                investor client = currentBroker.getClientByUsername(clientUsername);
                if (client != null) {
                    double newInvestment = currentBroker.getInvestments().getOrDefault(client, 0.0) + totalRevenue;
                    currentBroker.getInvestments().put(client, newInvestment);

                    Toast.makeText(this, "Sold " + sellQuantity + " shares of " + stockName + " for client: " + clientUsername, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Client not found.", Toast.LENGTH_SHORT).show();
                }

                displayStocks();
            } else {
                Toast.makeText(this, "Quantity is required.", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }


    private void displayTotalValue() {
        double totalInvestments = currentBroker.getInvestments().values().stream()
                .mapToDouble(Double::doubleValue)
                .sum();

        resultsTextView.setText("Total Investment Value: $" + totalInvestments);
    }

    private void showBalance() {
        Double balance = walletDatabaseHelper.getBalance(currentUsername);
        currentBroker.getWallet().setBalance(balance);
        balance = currentBroker.getWallet().getBalance();
        resultsTextView.setText("Current Balance: $" + balance);
    }
    public void displayBrokerStocks(String username) {
        Map<String, Integer> stockHoldings = stockDatabaseHelper.getUserStockHoldings(username);
        StringBuilder result = new StringBuilder("Current Stock Portfolio:\n");

        if (stockHoldings.isEmpty()) {
            result.append("No stocks available.");
        } else {
            for (Map.Entry<String, Integer> entry : stockHoldings.entrySet()) {
                result.append("Stock: ").append(entry.getKey())
                        .append(", Quantity: ").append(entry.getValue()).append("\n");
            }
        }
        resultsTextView.setText(result.toString());
    }
}
