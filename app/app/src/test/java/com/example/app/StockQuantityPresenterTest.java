import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

public class StockQuantityPresenterTest {

    @Mock
    private StockQuantityView mockView;

    @Mock
    private StockDatabaseHelper mockStockDatabaseHelper;

    @Mock
    private WalletDatabaseHelper mockWalletDatabaseHelper;

    private StockQuantityPresenter presenter;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        presenter = new StockQuantityPresenter(mockView, mockStockDatabaseHelper, mockWalletDatabaseHelper);
    }

    @Test
    public void loadStocks_noStocks_showsNoStocksMessage() {
        // Μοκάρουμε το κενό portfolio
        when(mockStockDatabaseHelper.getUserStockHoldings("testUser")).thenReturn(Map.of());

        presenter.loadStocks("testUser");

        verify(mockView).showStocks("Current Stock Portfolio:\nNo stocks available.");
    }

    @Test
    public void loadStocks_withStocks_showsStocks() {
        // Μοκάρουμε την κατάσταση με μετοχές
        Map<String, Integer> stockHoldings = Map.of(
                "AAPL", 10,
                "GOOGL", 5
        );
        when(mockStockDatabaseHelper.getUserStockHoldings("testUser")).thenReturn(stockHoldings);

        presenter.loadStocks("testUser");

        verify(mockView).showStocks("Current Stock Portfolio:\nStock: AAPL, Quantity: 10\nStock: GOOGL, Quantity: 5\n");
    }

    @Test
    public void loadBalance_showsBalance() {
        // Μοκάρουμε το balance του χρήστη
        when(mockWalletDatabaseHelper.getBalance("testUser")).thenReturn(1000.0);

        presenter.loadBalance("testUser");

        verify(mockView).showBalance("Balance: $1000.0");
    }

    @Test
    public void loadTotalValue_showsTotalValue() {
        // Μοκάρουμε την αξία του portfolio
        Map<String, Integer> stockHoldings = Map.of(
                "AAPL", 10,
                "GOOGL", 5
        );
        when(mockStockDatabaseHelper.getUserStockHoldings("testUser")).thenReturn(stockHoldings);

        Map<String, Double> stockPrices = Map.of(
                "AAPL", 150.0,
                "GOOGL", 2800.0
        );

        presenter.loadTotalValue("testUser");

        double expectedTotalValue = (10 * 150.0) + (5 * 2800.0);
        verify(mockView).showTotalValue("Total Portfolio Value: $" + expectedTotalValue);
    }

    @Test
    public void handleBuyStock_insufficientBalance_showsError() {
        // Μοκάρουμε την περίπτωση όπου ο χρήστης δεν έχει αρκετό υπόλοιπο
        when(mockWalletDatabaseHelper.getBalance("testUser")).thenReturn(100.0);

        presenter.handleBuyStock("testUser", "AAPL", 10, 150.0);

        verify(mockView).showError("Insufficient balance to buy AAPL");
    }

    @Test
    public void handleBuyStock_success_showsSuccess() {
        // Μοκάρουμε την περίπτωση όπου ο χρήστης έχει αρκετό υπόλοιπο
        when(mockWalletDatabaseHelper.getBalance("testUser")).thenReturn(2000.0);

        presenter.handleBuyStock("testUser", "AAPL", 10, 150.0);

        verify(mockView).showSuccess("Bought 10 shares of AAPL");
        verify(mockView).showBalance("Balance: $1000.0");  // Ενημερωμένο υπόλοιπο
    }

    @Test
    public void handleSellStock_insufficientShares_showsError() {
        // Μοκάρουμε την περίπτωση όπου ο χρήστης δεν έχει αρκετές μετοχές
        Map<String, Integer> stockHoldings = Map.of("AAPL", 5);
        when(mockStockDatabaseHelper.getUserStockHoldings("testUser")).thenReturn(stockHoldings);

        presenter.handleSellStock("testUser", "AAPL", 10, 150.0);

        verify(mockView).showError("Insufficient shares to sell.");
    }

    @Test
    public void handleSellStock_success_showsSuccess() {
        // Μοκάρουμε την περίπτωση όπου ο χρήστης έχει αρκετές μετοχές
        Map<String, Integer> stockHoldings = Map.of("AAPL", 10);
        when(mockStockDatabaseHelper.getUserStockHoldings("testUser")).thenReturn(stockHoldings);

        presenter.handleSellStock("testUser", "AAPL", 5, 150.0);

        verify(mockView).showSuccess("Sold 5 shares of AAPL");
        verify(mockView).showBalance("Balance: $1250.0");  // Ενημερωμένο υπόλοιπο
    }

    @Test
    public void navigateToPortfolio_navigatesToPortfolio() {
        presenter.navigateToPortfolio("testUser");

        verify(mockView).navigateToPortfolio("testUser");
    }

    @Test
    public void loadAvailableStocksToRemove_noStocks_showsError() {
        // Μοκάρουμε το κενό portfolio
        when(mockStockDatabaseHelper.getUserStockHoldings("testUser")).thenReturn(Map.of());

        presenter.loadAvailableStocksToRemove("testUser");

        verify(mockView).showError("No stocks available to remove.");
    }

    @Test
    public void loadAvailableStocksToRemove_withStocks_showsAvailableStocks() {
        // Μοκάρουμε την κατάσταση με μετοχές
        Map<String, Integer> stockHoldings = Map.of("AAPL", 10, "GOOGL", 5);
        when(mockStockDatabaseHelper.getUserStockHoldings("testUser")).thenReturn(stockHoldings);

        presenter.loadAvailableStocksToRemove("testUser");

        verify(mockView).showAvailableStocksToRemove(new String[]{"AAPL", "GOOGL"});
    }
}
