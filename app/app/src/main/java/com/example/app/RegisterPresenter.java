package com.example.app;

import com.example.app.domain.*;

public class RegisterPresenter {
    private final RegisterView view;
    private final DatabaseHelper databaseHelper;

    public RegisterPresenter(RegisterView view, DatabaseHelper databaseHelper) {
        this.view = view;
        this.databaseHelper = databaseHelper;
    }

    public void onAccountTypeSelected(String type) {
        view.toggleBrokerFields(type.equals("Broker"));
    }

    public void handleRegistration(String username, String password, String email, String type, String commissionRateText, String minimumAmountText) {
        if (username.isEmpty() || password.isEmpty() || email.isEmpty()) {
            view.showErrorMessage("All fields are required.");
            return;
        }

        if (type.equals("Broker")) {
            if (commissionRateText.isEmpty() || minimumAmountText.isEmpty()) {
                view.showErrorMessage("Please fill in all Broker-specific fields.");
                return;
            }

            try {
                double commissionRate = Double.parseDouble(commissionRateText);
                double minimumAmount = Double.parseDouble(minimumAmountText);

                Broker newBroker = new Broker(username, password, "Broker", generateUniqueId(), email, commissionRate, minimumAmount);
                if (databaseHelper.addBroker(newBroker)) {
                    view.showSuccessMessage("Broker registered successfully!");
                    view.clearInputFields();
                } else {
                    view.showErrorMessage("Failed to register Broker.");
                }
            } catch (NumberFormatException e) {
                view.showErrorMessage("Invalid input for commission rate or minimum amount.");
            }
        } else if (type.equals("Investor")) {
            investor newInvestor = new investor(username, password, "Investor", generateUniqueId(), email);
            if (databaseHelper.addInvestor(newInvestor)) {
                view.showSuccessMessage("Investor registered successfully!");
                view.clearInputFields();
            } else {
                view.showErrorMessage("Failed to register Investor.");
            }
        }
    }

    private int generateUniqueId() {
        return (int) (System.currentTimeMillis() % Integer.MAX_VALUE);
    }
}
