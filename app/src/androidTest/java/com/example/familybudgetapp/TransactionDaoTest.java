package com.example.familybudgetapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import android.content.Context;
import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.familybudgetapp.Database.AppDatabase;
import com.example.familybudgetapp.Database.TransactionDao;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import java.util.List;

/**
 * Κλάση αυτόματων ελέγχων για τον TransactionDao.
 * Επαληθεύει την ορθή ανάκτηση συναλλαγών βάσει τύπου λογαριασμού και ID μέλους.
 */
@RunWith(AndroidJUnit4.class)
public class TransactionDaoTest {

    private AppDatabase db;
    private TransactionDao transactionDao;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class).build();
        transactionDao = db.transactionDao();
    }

    @After
    public void closeDb() {
        db.close();
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι η μέθοδος getPersonalTransactionsByMemberId 
     * επιστρέφει μόνο τις συναλλαγές που αφορούν προσωπικούς λογαριασμούς.
     */
    @Test
    public void testGetPersonalTransactions() {
        Transaction t1 = new Transaction(100f, "2026-01-12", "Salary", "Personal Account", "Deposit", 1);
        Transaction t2 = new Transaction(50f, "2026-01-12", "Coffee", "Family Account", "Withdraw", 1);
        
        transactionDao.insert(t1);
        transactionDao.insert(t2);

        List<Transaction> personal = transactionDao.getPersonalTransactionsByMemberId(1);
        assertEquals(1, personal.size());
        assertEquals("Personal Account", personal.get(0).getAccountType());
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η ανάκτηση μιας συγκεκριμένης συναλλαγής 
     * βάσει του transactionId και memberId λειτουργεί ορθά.
     */
    @Test
    public void testGetTransactionById() {
        Transaction t = new Transaction(20f, "2026-01-12", "Test", "Personal Account", "Withdraw", 1);
        long id = transactionDao.insert(t);
        
        Transaction retrieved = transactionDao.getTransactionById(1, (int) id);
        assertNotNull(retrieved);
        assertEquals(20f, retrieved.getAmount(), 0.0);
    }
}