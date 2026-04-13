package com.example.familybudgetapp;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Κλάση αυτόματων ελέγχων για την οντότητα FamilyAccount.
 * Ελέγχει τη σωστή διαχείριση των κοινών οικογενειακών κεφαλαίων.
 */
public class FamilyAccountTest {

    private FamilyAccount familyAccount;

    @Before
    public void setUp() {
        familyAccount = new FamilyAccount("Family Savings");
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι ένας νέος οικογενειακός λογαριασμός 
     * ξεκινά με μηδενικό υπόλοιπο.
     */
    @Test
    public void testInitialBalance() {
        assertEquals(0, familyAccount.getBalance(), 0.001);
    }

    /**
     * Σκοπός: Ο έλεγχος διαπιστώνει αν η μέθοδος deposit αυξάνει 
     * ορθά το υπόλοιπο του κοινού λογαριασμού.
     */
    @Test
    public void testDeposit() {
        familyAccount.deposit(250.0f);
        assertEquals(250.0f, familyAccount.getBalance(), 0.001);
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η ανάληψη (withdraw) αφαιρεί 
     * το σωστό ποσό από το διαθέσιμο υπόλοιπο της οικογένειας.
     */
    @Test
    public void testWithdraw() {
        familyAccount.deposit(500.0f);
        familyAccount.withdraw(150.0f);
        assertEquals(350.0f, familyAccount.getBalance(), 0.001);
    }
}