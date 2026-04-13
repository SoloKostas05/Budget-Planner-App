package com.example.familybudgetapp;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;

/**
 * Κλάση αυτόματων ελέγχων για τον TransactionAdapter.
 * Επαληθεύει την ορθή σύνδεση των δεδομένων συναλλαγών με τη λίστα του RecyclerView.
 */
public class TransactionAdapterTest {

    private TransactionAdapter adapter;
    private List<Transaction> testTransactions;

    @Before
    public void setUp() {
        testTransactions = new ArrayList<>();
        testTransactions.add(new Transaction(100.0f, "12/01/2026", "Salary", "Personal Account", "Deposit", 1));
        testTransactions.add(new Transaction(50.0f, "13/01/2026", "Rent", "Personal Account", "Withdraw", 1));
        
        adapter = new TransactionAdapter(testTransactions);
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι ο Adapter επιστρέφει τον σωστό αριθμό 
     * στοιχείων (item count) βάσει της λίστας συναλλαγών που του παρέχεται.
     */
    @Test
    public void testGetItemCount() {
        assertEquals(2, adapter.getItemCount());
    }
}