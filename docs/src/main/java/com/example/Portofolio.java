import java.util.HashMap;
import java.util.Map;

public class Portofolio {
    private Map<Stock, Integer> stocks; // Μετοχές και ποσότητες
    private double totalValue;

    public Portofolio() {
        this.stocks = new HashMap<>();
        this.totalValue = 0.0;
    }

    public void updatePortfolio(Transaction transaction) {
        Stock stock = transaction.getStock();
        int quantity = transaction.getQuantity();
        String type = transaction.getTransactionType();

        if (type.equalsIgnoreCase("BUY")) {
            stocks.put(stock, stocks.getOrDefault(stock, 0) + quantity);
        } else if (type.equalsIgnoreCase("SELL")) {
            if (stocks.containsKey(stock)) {
                int currentQuantity = stocks.get(stock);
                if (currentQuantity > quantity) {
                    stocks.put(stock, currentQuantity - quantity);
                } else {
                    stocks.remove(stock);
                }
            }
        }
        recalculateTotalValue();
    }

    private void recalculateTotalValue() {
        totalValue = 0.0;
        for (Map.Entry<Stock, Integer> entry : stocks.entrySet()) {
            Stock stock = entry.getKey();
            int quantity = entry.getValue();
            totalValue += stock.getprice() * quantity;
        }
    }

    public double getTotalValue() {
        return totalValue;
    }

    public Map<Stock, Integer> getStocks() {
        return stocks;
    }


}