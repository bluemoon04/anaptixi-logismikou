package com.example.app;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.app.domain.Broker;
import com.example.app.domain.investor;

public class RegisterActivity extends AppCompatActivity {

    private EditText etUsername, etPassword, etEmail, etCommissionRate, etMinimumAmount;
    private Spinner spinnerType;
    private Button btnRegister;

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize views
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etEmail = findViewById(R.id.etEmail);
        etCommissionRate = findViewById(R.id.etCommissionRate);
        etMinimumAmount = findViewById(R.id.etMinimumAmount);
        spinnerType = findViewById(R.id.spinnerType);
        btnRegister = findViewById(R.id.btnRegister);

        // Initialize database helper
        databaseHelper = new DatabaseHelper(this);

        // Set up Spinner choices
        String[] accountTypes = {"Investor", "Broker"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, accountTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(adapter);

        // Show/Hide Broker-specific fields based on account type selection
        spinnerType.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                String selectedType = spinnerType.getSelectedItem().toString();
                if (selectedType.equals("Broker")) {
                    etCommissionRate.setVisibility(View.VISIBLE);
                    etMinimumAmount.setVisibility(View.VISIBLE);
                } else {
                    etCommissionRate.setVisibility(View.GONE);
                    etMinimumAmount.setVisibility(View.GONE);
                }
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
            }
        });

        // Register button functionality
        btnRegister.setOnClickListener(v -> handleRegistration());
    }

    private void handleRegistration() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String type = spinnerType.getSelectedItem().toString();

        // Validate inputs
        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password) || TextUtils.isEmpty(email)) {
            Toast.makeText(this, "All fields are required.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (type.equals("Broker")) {
            // Get Broker-specific inputs
            String commissionRateText = etCommissionRate.getText().toString().trim();
            String minimumAmountText = etMinimumAmount.getText().toString().trim();

            if (TextUtils.isEmpty(commissionRateText) || TextUtils.isEmpty(minimumAmountText)) {
                Toast.makeText(this, "Please fill in all Broker-specific fields.", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double commissionRate = Double.parseDouble(commissionRateText);
                double minimumAmount = Double.parseDouble(minimumAmountText);

                // Create Broker object
                Broker newBroker = new Broker(username, password, "Broker", generateUniqueId(), email, commissionRate, minimumAmount);
                if (databaseHelper.addBroker(newBroker)) {
                    Toast.makeText(this, "Broker registered successfully!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Failed to register Broker.", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid input for commission rate or minimum amount.", Toast.LENGTH_SHORT).show();
            }
        } else if (type.equals("Investor")) {
            // Create Investor object
            investor newInvestor = new investor(username, password, "Investor", generateUniqueId(), email);
            if (databaseHelper.addInvestor(newInvestor)) {
                Toast.makeText(this, "Investor registered successfully!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Failed to register Investor.", Toast.LENGTH_SHORT).show();
            }
        }

        // Clear input fields after registration
        clearFields();
    }

    private int generateUniqueId() {
        return (int) (System.currentTimeMillis() % Integer.MAX_VALUE);
    }

    private void clearFields() {
        etUsername.setText("");
        etPassword.setText("");
        etEmail.setText("");
        etCommissionRate.setText("");
        etMinimumAmount.setText("");
        spinnerType.setSelection(0); // Reset spinner to default (Investor)
    }
}
