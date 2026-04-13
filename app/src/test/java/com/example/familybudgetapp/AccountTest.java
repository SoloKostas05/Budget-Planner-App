package com.example.familybudgetapp;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Κλάση αυτόματων ελέγχων για την οντότητα Account.
 * Ελέγχει τη βασική λειτουργικότητα των τραπεζικών λογαριασμών.
 */
public class AccountTest {

    private Account account;

    @Before
    public void setUp() {
        account = new Account("Savings");
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι κατά τη δημιουργία ενός νέου 
     * λογαριασμού, το αρχικό υπόλοιπο είναι μηδενικό.
     */
    @Test
    public void testInitialBalance() {
        assertEquals(0, account.getBalance(), 0.001);
    }

    /**
     * Σκοπός: Ο έλεγχος διαπιστώνει αν η μέθοδος deposit αυξάνει 
     * σωστά το υπόλοιπο του λογαριασμού κατά το ποσό της κατάθεσης.
     */
    @Test
    public void testDeposit() {
        account.deposit(100.50f);
        assertEquals(100.50f, account.getBalance(), 0.001);
    }

    /**
     * Σκοπός: Ο έλεγχος επιβεβαιώνει ότι η ανάληψη (withdraw) μειώνει 
     * το υπόλοιπο όταν υπάρχει επαρκές διαθέσιμο ποσό.
     */
    @Test
    public void testWithdrawSuccess() {
        account.deposit(50.0f);
        account.withdraw(20.0f);
        assertEquals(30.0f, account.getBalance(), 0.001);
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι δεν επιτρέπεται η ανάληψη ποσού 
     * μεγαλύτερου από το τρέχον υπόλοιπο του λογαριασμού.
     */
    @Test
    public void testWithdrawFailInsufficientFunds() {
        account.deposit(10.0f);
        account.withdraw(50.0f);
        // Το υπόλοιπο πρέπει να παραμείνει 10 αφού η ανάληψη απέτυχε
        assertEquals(10.0f, account.getBalance(), 0.001);
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει την ορθή λειτουργία της μεθόδου 
     * setBalance για τον άμεσο καθορισμό του υπολοίπου.
     */
    @Test
    public void testSetBalance() {
        account.setBalance(500.0f);
        assertEquals(500.0f, account.getBalance(), 0.001);
    }

    @Test
    public void testAccountIdentity() {
        account.setAccountId(123);
        assertEquals(123, account.getAccountId());

        assertEquals("Savings", account.getType());
        assertEquals("Savings", account.getAccountName()); // getAccountName returns type

        account.setType("Checking");
        assertEquals("Checking", account.getType());
    }

    @Test
    public void testSetMethod() {
        // Test the 'set' method which directly sets balance
        account.set(99.9f);
        assertEquals(99.9f, account.getBalance(), 0.001);
    }
}