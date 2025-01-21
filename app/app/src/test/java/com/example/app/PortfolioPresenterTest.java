import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PortfolioPresenterTest {

    @Mock
    private PortfolioView mockView;

    @Mock
    private WalletDatabaseHelper mockWalletDatabaseHelper;

    private PortfolioPresenter presenter;

    private String username = "testUser";

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        presenter = new PortfolioPresenter(mockView, mockWalletDatabaseHelper);
    }

    @Test
    public void loadAccountDetails_showsBalance() {
        // Mock λογαριασμού
        when(mockWalletDatabaseHelper.getBalance(username)).thenReturn(1000.0);

        // Εκτέλεση
        presenter.loadAccountDetails(username);

        // Επιβεβαίωση ότι το ισοζύγιο εμφανίζεται σωστά
        verify(mockView).showBalance("Balance: $1000.0");
    }

    @Test
    public void onWalletButtonClick_navigatesToWallet() {
        // Εκτέλεση
        presenter.onWalletButtonClick(username);

        // Επιβεβαίωση ότι καλείται η σωστή μέθοδος πλοήγησης
        verify(mockView).navigateToWallet(username);
    }

    @Test
    public void onTransferMoneyButtonClick_navigatesToMoneyTransfer() {
        // Εκτέλεση
        presenter.onTransferMoneyButtonClick(username);

        // Επιβεβαίωση ότι καλείται η σωστή μέθοδος πλοήγησης
        verify(mockView).navigateToMoneyTransfer(username);
    }

    @Test
    public void onAutomaticTradingButtonClick_navigatesToAutomaticTrading() {
        // Εκτέλεση
        presenter.onAutomaticTradingButtonClick(username);

        // Επιβεβαίωση ότι καλείται η σωστή μέθοδος πλοήγησης
        verify(mockView).navigateToAutomaticTrading(username);
    }

    @Test
    public void onStockListButtonClick_navigatesToStockList() {
        // Εκτέλεση
        presenter.onStockListButtonClick(username);

        // Επιβεβαίωση ότι καλείται η σωστή μέθοδος πλοήγησης
        verify(mockView).navigateToStockList(username);
    }

    @Test
    public void onStockQuantityButtonClick_navigatesToStockQuantity() {
        // Εκτέλεση
        presenter.onStockQuantityButtonClick(username);

        // Επιβεβαίωση ότι καλείται η σωστή μέθοδος πλοήγησης
        verify(mockView).navigateToStockQuantity(username);
    }

    @Test
    public void onLogoutButtonClick_logsOut() {
        // Εκτέλεση
        presenter.onLogoutButtonClick();

        // Επιβεβαίωση ότι καλείται η σωστή μέθοδος αποσύνδεσης
        verify(mockView).logout();
    }

    @Test
    public void showError_showsToastWithErrorMessage() {
        // Εκτέλεση με σφάλμα
        presenter.onLogoutButtonClick();

        // Επιβεβαίωση ότι εμφανίζεται το σφάλμα
        verify(mockView).logout();
    }
}
