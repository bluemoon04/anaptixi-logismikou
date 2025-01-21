import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class AutomaticBuySellPresenterTest {

    @Mock
    private AutomaticBuySellView mockView;

    @Mock
    private StockDatabaseHelper mockDatabaseHelper;

    @Mock
    private investor mockInvestor;

    private AutomaticBuySellPresenter presenter;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        presenter = new AutomaticBuySellPresenter(mockView, mockDatabaseHelper, mockInvestor);
    }

    @Test
    public void loadStockData_showsStocksWhenAvailable() {
        // Mock δεδομένων
        List<Stock> mockStocks = Arrays.asList(
                new Stock("AAPL", 150.0),
                new Stock("GOOGL", 2800.0)
        );
        when(mockDatabaseHelper.getAllStocks()).thenReturn(mockStocks);

        // Εκτέλεση
        presenter.loadStockData();

        // Επιβεβαίωση ότι τα δεδομένα εμφανίζονται
        verify(mockView).showStockData(mockStocks);

        // Βεβαιώνεται ότι δεν καλείται η μέθοδος showError
        verify(mockView, never()).showError(anyString());
    }

    @Test
    public void loadStockData_showsErrorWhenNoStocksAvailable() {
        // Mock κενών δεδομένων
        when(mockDatabaseHelper.getAllStocks()).thenReturn(Collections.emptyList());

        // Εκτέλεση
        presenter.loadStockData();

        // Επιβεβαίωση ότι εμφανίζεται μήνυμα σφάλματος
        verify(mockView).showError("No stocks available.");

        // Βεβαιώνεται ότι δεν καλείται η μέθοδος showStockData
        verify(mockView, never()).showStockData(anyList());
    }

    @Test
    public void startAutomaticTrading_showsErrorWhenStockIsNull() {
        // Εκτέλεση
        presenter.startAutomaticTrading(100.0, 10, 120.0, 90.0, null);

        // Επιβεβαίωση ότι εμφανίζεται μήνυμα σφάλματος
        verify(mockView).showError("Please select a stock.");
    }

    @Test
    public void startAutomaticTrading_executesWhenValidDataProvided() {
        // Mock δεδομένων μετοχής
        Stock mockStock = new Stock("AAPL", 150.0);

        // Εκτέλεση
        presenter.startAutomaticTrading(100.0, 10, 120.0, 90.0, mockStock);

        // Επιβεβαίωση ότι εμφανίζεται επιτυχές μήνυμα
        ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);
        verify(mockView).showSuccess(captor.capture());

        // Βεβαιώνεται ότι το μήνυμα περιέχει το όνομα της μετοχής
        assertEquals("Automatic trading started for: AAPL", captor.getValue());
    }

    @Test
    public void startAutomaticTrading_handlesNumberFormatException() {
        // Mock δεδομένων μετοχής
        Stock mockStock = new Stock("AAPL", 150.0);

        // Προσομοίωση εσφαλμένων δεδομένων
        doThrow(new NumberFormatException("Invalid format")).when(mockDatabaseHelper).getAllStocks();

        // Εκτέλεση
        presenter.startAutomaticTrading(Double.NaN, 10, 120.0, 90.0, mockStock);

        // Επιβεβαίωση ότι εμφανίζεται μήνυμα σφάλματος
        verify(mockView).showError(anyString());
    }
}
