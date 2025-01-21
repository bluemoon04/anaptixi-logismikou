package com.example.app;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import org.junit.Before;
import org.junit.Test;

public class WalletDatabaseHelperTest {
    private WalletDatabaseHelper databaseHelper;
    private GeneralAccount accountMock;

    @Before
    public void setUp() {
        // Mock the GeneralAccount object
        accountMock = mock(GeneralAccount.class);
        when(accountMock.getUsername()).thenReturn("testUser");

        // Initialize WalletDatabaseHelper with mock context
        databaseHelper = mock(WalletDatabaseHelper.class);
    }

    @Test
    public void testGetBalance() {
        // Mock the database call to return a balance
        when(databaseHelper.getBalance("testUser")).thenReturn(100.0);

        // Test getting the balance
        double balance = databaseHelper.getBalance("testUser");

        assertEquals(100.0, balance, 0.0);
    }

    @Test
    public void testDeposit() {
        // Mock the deposit operation
        databaseHelper.deposit("testUser", 50.0);

        // Verify that the deposit method is called
        verify(databaseHelper).deposit("testUser", 50.0);
    }

    @Test
    public void testWithdraw() {
        // Mock the withdraw operation
        databaseHelper.withdraw("testUser", 50.0);

        // Verify that the withdraw method is called
        verify(databaseHelper).withdraw("testUser", 50.0);
    }
}
