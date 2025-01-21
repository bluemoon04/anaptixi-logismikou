import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class MoneyTransferPresenterTest {

    @Mock
    private MoneyTransferView mockView;

    @Mock
    private WalletDatabaseHelper mockWalletDatabaseHelper;

    @Mock
    private DatabaseHelper mockDatabaseHelper;

    @Mock
    private GeneralAccount mockAccount;

    private MoneyTransferPresenter presenter;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        presenter = new MoneyTransferPresenter(mockView, mockWalletDatabaseHelper, mockDatabaseHelper, mockAccount);
    }

    @Test
    public void loadBalance_showsBalanceCorrectly() {
        // Mock δεδομένα υπολοίπου
        when(mockAccount.getUsername()).thenReturn("testUser");
        when(mockWalletDatabaseHelper.getBalance("testUser")).thenReturn(500.0);

        // Εκτέλεση
        presenter.loadBalance();

        // Επιβεβαίωση ότι καλείται η σωστή μέθοδος στο View
        verify(mockView).showBalance("Balance: $500.0");
    }

    @Test
    public void loadAccounts_showsAccountsForInvestor() {
        // Mock για investor
        when(mockAccount instanceof investor).thenReturn(true);
        List<String> mockBrokers = List.of("Broker1", "Broker2");
        when(mockDatabaseHelper.getBrokers()).thenReturn(mockBrokers);

        // Εκτέλεση
        presenter.loadAccounts();

        // Επιβεβαίωση ότι καλείται η σωστή μέθοδος στο View
        verify(mockView).showAccounts(mockBrokers);
    }

    @Test
    public void loadAccounts_showsAccountsForBroker() {
        // Mock για broker
        Broker mockBroker = mock(Broker.class);
        when(mockAccount instanceof Broker).thenReturn(true);
        when(mockBroker.getUsername()).thenReturn("testBroker");

        List<String> investors = List.of("Investor1", "Investor2");
        when(mockDatabaseHelper.getBrokers()).thenReturn(Collections.singletonList("AnotherBroker"));

        // Επανάληψη επενδύσεων
        when(mockBroker.getInvestments()).thenReturn(Collections.singletonMap(new investor("Investor1"), 1000.0));

        presenter = new MoneyTransferPresenter(mockView, mockWalletDatabaseHelper, mockDatabaseHelper, mockBroker);

        // Εκτέλεση
        presenter.loadAccounts();

        // Επιβεβαίωση για τους διαθέσιμους λογαριασμούς
        ArgumentCaptor<List<String>> captor = ArgumentCaptor.forClass(List.class);
        verify(mockView).showAccounts(captor.capture());
        List<String> capturedAccounts = captor.getValue();
        assertEquals(3, capturedAccounts.size());
        assertEquals("Investor1", capturedAccounts.get(0));
    }

    @Test
    public void handleTransfer_showsErrorForInvalidAmount() {
        // Εκτέλεση με ποσό <= 0
        presenter.handleTransfer("testUser", 0);

        // Επιβεβαίωση ότι εμφανίζεται σφάλμα
        verify(mockView).showError("Amount must be greater than zero.");
    }

    @Test
    public void handleTransfer_showsErrorWhenAccountNotFound() {
        // Mock ότι δεν υπάρχει ο λογαριασμός
        when(mockDatabaseHelper.getAccount("missingUser")).thenReturn(null);

        // Εκτέλεση
        presenter.handleTransfer("missingUser", 100.0);

        // Επιβεβαίωση ότι εμφανίζεται μήνυμα σφάλματος
        verify(mockView).showError("Selected account not found.");
    }

    @Test
    public void handleTransfer_executesSuccessfulTransfer() {
        // Mock λογαριασμού και δεδομένων
        when(mockAccount.getUsername()).thenReturn("senderUser");
        when(mockWalletDatabaseHelper.getBalance("senderUser")).thenReturn(1000.0);

        GeneralAccount mockRecipient = mock(GeneralAccount.class);
        when(mockDatabaseHelper.getAccount("recipientUser")).thenReturn(mockRecipient);

        // Εκτέλεση
        presenter.handleTransfer("recipientUser", 500.0);

        // Επιβεβαίωση επιτυχούς συναλλαγής
        verify(mockWalletDatabaseHelper).withdraw("senderUser", 500.0);
        verify(mockWalletDatabaseHelper).deposit("recipientUser", 500.0);
        verify(mockView).showSuccess("Transfer successful to recipientUser.");
    }

    @Test
    public void handleTransfer_showsErrorForInsufficientFunds() {
        // Mock λογαριασμού και δεδομένων
        when(mockAccount.getUsername()).thenReturn("senderUser");
        when(mockWalletDatabaseHelper.getBalance("senderUser")).thenReturn(100.0);

        GeneralAccount mockRecipient = mock(GeneralAccount.class);
        when(mockDatabaseHelper.getAccount("recipientUser")).thenReturn(mockRecipient);

        // Εκτέλεση
        presenter.handleTransfer("recipientUser", 500.0);

        // Επιβεβαίωση ότι εμφανίζεται μήνυμα σφάλματος
        verify(mockView).showError("Insufficient funds.");
    }
}
