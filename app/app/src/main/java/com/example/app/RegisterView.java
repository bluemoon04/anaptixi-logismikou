package com.example.app;

public interface RegisterView {
    void showErrorMessage(String message);
    void showSuccessMessage(String message);
    void clearInputFields();
    void toggleBrokerFields(boolean show);
}