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



public class RegisterActivity extends AppCompatActivity implements RegisterView {
    private EditText etUsername, etPassword, etEmail, etCommissionRate, etMinimumAmount;
    private Spinner spinnerType;
    private Button btnRegister;
    private RegisterPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etEmail = findViewById(R.id.etEmail);
        etCommissionRate = findViewById(R.id.etCommissionRate);
        etMinimumAmount = findViewById(R.id.etMinimumAmount);
        spinnerType = findViewById(R.id.spinnerType);
        btnRegister = findViewById(R.id.btnRegister);

        DatabaseHelper databaseHelper = new DatabaseHelper(this);
        presenter = new RegisterPresenter(this, databaseHelper);

        String[] accountTypes = {"Investor", "Broker"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, accountTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(adapter);

        spinnerType.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                presenter.onAccountTypeSelected(spinnerType.getSelectedItem().toString());
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
            }
        });

        btnRegister.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String type = spinnerType.getSelectedItem().toString();
            String commissionRateText = etCommissionRate.getText().toString().trim();
            String minimumAmountText = etMinimumAmount.getText().toString().trim();

            presenter.handleRegistration(username, password, email, type, commissionRateText, minimumAmountText);
        });
    }

    @Override
    public void showErrorMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void showSuccessMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void clearInputFields() {
        etUsername.setText("");
        etPassword.setText("");
        etEmail.setText("");
        etCommissionRate.setText("");
        etMinimumAmount.setText("");
        spinnerType.setSelection(0);
    }

    @Override
    public void toggleBrokerFields(boolean show) {
        int visibility = show ? View.VISIBLE : View.GONE;
        etCommissionRate.setVisibility(visibility);
        etMinimumAmount.setVisibility(visibility);
    }
}

