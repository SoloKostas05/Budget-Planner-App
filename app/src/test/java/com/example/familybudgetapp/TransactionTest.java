package com.example.familybudgetapp;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Κλάση αυτόματων ελέγχων για την οντότητα Transaction.
 * Ελέγχει την ορθή αποθήκευση στοιχείων και τη λογική επικύρωσης υπολοίπου.
 */
public class TransactionTest {

    private Transaction transaction;

    @Before
    public void setUp() {
        // Δημιουργία μιας δοκιμαστικής συναλλαγής ανάληψης
        transaction = new Transaction(50.0f, "12/01/2026", "Groceries", "Personal Account", "Withdraw", 1);
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι η μέθοδος checkComparedToBalance επιστρέφει false
     * όταν το ποσό της ανάληψης υπερβαίνει το διαθέσιμο υπόλοιπο.
     */
    @Test
    public void testInsufficientBalanceForWithdrawal() {
        float currentBalance = 30.0f;
        assertFalse(transaction.checkComparedToBalance(currentBalance));
    }

    /**
     * Σκοπός: Ο έλεγχος διαπιστώνει ότι η μέθοδος checkComparedToBalance επιτρέπει
     * τη συναλλαγή όταν το υπόλοιπο επαρκεί.
     */
    @Test
    public void testSufficientBalanceForWithdrawal() {
        float currentBalance = 100.0f;
        assertTrue(transaction.checkComparedToBalance(currentBalance));
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι η μέθοδος toString παράγει μια σωστά 
     * διαμορφωμένη συμβολοσειρά με όλα τα απαραίτητα στοιχεία της συναλλαγής.
     */
    @Test
    public void testToStringFormatting() {
        String expected = "Withdraw:of 50.0 at 12/01/2026 to:  Personal Account, notes: Groceries";
        assertEquals(expected, transaction.toString());
    }
    @Test
    public void testGettersAndSetters() {
        // Test Amount
        transaction.setAmount(100.0f);
        assertEquals(100.0f, transaction.getAmount(), 0.001);

        // Test Date
        transaction.setDate("01/01/2026");
        assertEquals("01/01/2026", transaction.getDate());

        // Test Reason
        transaction.setReason("Salary");
        assertEquals("Salary", transaction.getReason());

        // Test Account Type
        transaction.setAccountType("Savings");
        assertEquals("Savings", transaction.getAccountType());

        // Test Transaction Type
        transaction.setTransactionType("Deposit");
        assertEquals("Deposit", transaction.getTransactionType());

        // Test Member ID
        transaction.setMemberId(55);
        assertEquals(55, transaction.getMemberId());

        // Test Transaction ID
        transaction.setTransactionId(999);
        assertEquals(999, transaction.getTransactionId());
    }

    @Test
    public void testCheckComparedToBalance() {
        transaction.setTransactionType("Withdraw");
        transaction.setAmount(50.0f);

        // Balance 40 < Amount 50 -> Should be false
        assertFalse(transaction.checkComparedToBalance(40.0f));

        // Balance 60 > Amount 50 -> Should be true
        assertTrue(transaction.checkComparedToBalance(60.0f));
    }
}