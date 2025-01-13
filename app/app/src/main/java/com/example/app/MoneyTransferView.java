package com.example.app;

import java.util.*;

public interface MoneyTransferView {
    void showBalance(String balance);
    void showAccounts(List<String> accounts);
    void showError(String message);
    void showSuccess(String message);
}