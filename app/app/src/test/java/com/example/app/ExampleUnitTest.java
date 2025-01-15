package com.example.app;
import org.junit.Test;

import static org.junit.Assert.*;

import org.junit.Before;


import com.example.app.domain.Broker;
import com.example.app.domain.GeneralAccount;

public class WalletPresenterTest {

    private WalletPresenter walletPresenter;
    private WalletViewStub walletView;
    private WalletDAO walletDAO;
    private GeneralAccount account;

    @Before
    public void setUp() {
        walletView = new WalletViewStub();
        walletDAO = new WalletDAO();
        account = new GeneralAccount("testUser", "password", "Investor", 1, "test@mail.com");

        walletPresenter = new WalletPresenter(walletView, walletDAO, account);
    }

    @Test
    public void testLoadBalance() {
        walletDAO.deposit("testUser", 100.0);

        walletPresenter.loadBalance();

        assertEquals("Balance: $100.0", walletView.getDisplayedBalance());
    }

    @Test
    public void testHandleDepositValidAmount() {
        walletPresenter.handleDeposit(50.0);

        assertEquals(50.0, walletDAO.getBalance("testUser"), 0.001);
        assertEquals("Deposited $50.0", walletView.getSuccessMessage());
    }

    @Test
    public void testHandleDepositNegativeAmount() {
        walletPresenter.handleDeposit(-10.0);

        assertEquals(0.0, walletDAO.getBalance("testUser"), 0.001);
        assertEquals("Please enter a positive amount.", walletView.getErrorMessage());
    }

    @Test
    public void testHandleWithdrawValidAmount() {
        walletDAO.deposit("testUser", 100.0);

        walletPresenter.handleWithdraw(50.0);

        assertEquals(50.0, walletDAO.getBalance("testUser"), 0.001);
        assertEquals("Withdrew $50.0", walletView.getSuccessMessage());
    }

    @Test
    public void testHandleWithdrawInsufficientBalance() {
        walletPresenter.handleWithdraw(50.0);

        assertEquals(0.0, walletDAO.getBalance("testUser"), 0.001);
        assertEquals("Insufficient balance.", walletView.getErrorMessage());
    }

    @Test
    public void testNavigateToPortfolioAsBroker() {
        GeneralAccount brokerAccount = new Broker("brokerUser", "password", "Broker", 2, "broker@mail.com", 0.1, 50.0);
        walletPresenter = new WalletPresenter(walletView, walletDAO, brokerAccount);

        walletPresenter.navigateToPortfolio();

        assertEquals("brokerUser", walletView.getNavigatedUsername());
        assertTrue(walletView.isNavigatedToBroker());
    }

    @Test
    public void testNavigateToPortfolioAsInvestor() {
        walletPresenter.navigateToPortfolio();

        assertEquals("testUser", walletView.getNavigatedUsername());
        assertFalse(walletView.isNavigatedToBroker());
    }

    // Υποστηρικτική κλάση για την εξομοίωση του WalletView
    private static class WalletViewStub implements WalletView {
        private String displayedBalance;
        private String errorMessage;
        private String successMessage;
        private String navigatedUsername;
        private boolean navigatedToBroker;

        @Override
        public void showBalance(String balance) {
            this.displayedBalance = balance;
        }

        @Override
        public void showError(String message) {
            this.errorMessage = message;
        }

        @Override
        public void showSuccess(String message) {
            this.successMessage = message;
        }

        @Override
        public void navigateToPortfolio(String username, boolean isBroker) {
            this.navigatedUsername = username;
            this.navigatedToBroker = isBroker;
        }

        public String getDisplayedBalance() {
            return displayedBalance;
        }

        public String getErrorMessage() {
            return errorMessage;
        }

        public String getSuccessMessage() {
            return successMessage;
        }

        public String getNavigatedUsername() {
            return navigatedUsername;
        }

        public boolean isNavigatedToBroker() {
            return navigatedToBroker;
        }
    }
}
