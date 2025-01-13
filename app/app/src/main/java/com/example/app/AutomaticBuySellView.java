package com.example.app;

import com.example.app.domain.Stock;
import java.util.*;
public interface AutomaticBuySellView {
    void showStockData(List<Stock> stocks);
    void showError(String message);
    void showSuccess(String message);
}