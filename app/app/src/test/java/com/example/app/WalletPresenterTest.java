package com.example.app;

import org.junit.Before;
import org.junit.Test;
import static org.mockito.Mockito.*;

public class WalletPresenterTest {
    private WalletPresenter presenter;
    private WalletView viewMock;
    private WalletDatabaseHelper walletDatabaseHelperMock;
    private GeneralAccount accountMock;

    @Before
    public void setUp() {
        // Mock the WalletView and WalletDatabaseHelper
        viewMock = mock(WalletView.class);
        walletDatabaseHelperMock = mock(WalletDatabaseHelper.class);

        // Create a mock account
        accountMock = mock(GeneralAccount.class);
        when(accountMock.getUsername()).thenReturn("testUser");

        // Initialize presenter with mocks
        presenter = new WalletPresenter(viewMock, walletDatabaseHelperMock, accountMock);
    }

    @Test
    public void testLoadBalance() {
        // Mock the database call to return a balance
        when(walletDatabaseHelperMock.getBalance("testUser")).thenReturn(100.0);

        // Call the method
        presenter.loadBalance();

        // Verify that the view's showBalance method was called with the correct balance
        verify(viewMock).showBalance("Balance: $100.0");
    }

    @Test
    public void testHandleDepositSuccess() {
        // Setup the mock to simulate a successful deposit
        when(walletDatabaseHelperMock.getBalance("testUser")).thenReturn(100.0);

        // Simulate depositing 50
        presenter.handleDeposit(50.0);

        // Verify that the balance was updated and success message is shown
        verify(viewMock).showSuccess("Deposited $50.0");
        verify(viewMock).showBalance("Balance: $150.0");
    }

    @Test
    public void testHandleWithdrawSuccess() {
        // Mock the initial balance
        when(walletDatabaseHelperMock.getBalance("testUser")).thenReturn(100.0);

        // Simulate a successful withdraw
        presenter.handleWithdraw(50.0);

        // Verify that the balance was updated and success message is shown
        verify(viewMock).showSuccess("Withdrew $50.0");
        verify(viewMock).showBalance("Balance: $50.0");
    }

    @Test
    public void testHandleWithdrawInsufficientBalance() {
        // Mock the initial balance
        when(walletDatabaseHelperMock.getBalance("testUser")).thenReturn(30.0);

        // Simulate withdraw more than available balance
        presenter.handleWithdraw(50.0);

        // Verify that error message is shown for insufficient funds
        verify(viewMock).showError("Insufficient balance.");
    }

    @Test
    public void testHandleDepositNegativeAmount() {
        // Try to deposit a negative amount
        presenter.handleDeposit(-10.0);

        // Verify that error message is shown for invalid deposit
        verify(viewMock).showError("Please enter a positive amount.");
    }
}
