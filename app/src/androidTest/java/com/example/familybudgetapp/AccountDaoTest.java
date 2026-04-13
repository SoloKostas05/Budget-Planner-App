package com.example.familybudgetapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import android.content.Context;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.familybudgetapp.Database.AppDatabase;
import com.example.familybudgetapp.Database.AccountDao;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Κλάση αυτόματων ελέγχων για τον AccountDao.
 * Επαληθεύει την ορθή εκτέλεση των SQL ερωτημάτων (Insert, Select, Update) στη Room DB.
 */
@RunWith(AndroidJUnit4.class)
public class AccountDaoTest {

    private AppDatabase db;
    private AccountDao accountDao;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        // Δημιουργία in-memory βάσης για τις ανάγκες των tests
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class).build();
        accountDao = db.accountDao();
    }

    @After
    public void closeDb() {
        db.close();
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι ένας λογαριασμός εισάγεται σωστά 
     * στη βάση και μπορεί να ανακτηθεί βάσει του ID του.
     */
    @Test
    public void insertAndGetAccount() {
        Account account = new Account("Test Account");
        long id = accountDao.insert(account);
        
        Account retrieved = accountDao.getAccountById((int) id);
        assertNotNull(retrieved);
        assertEquals("Test Account", retrieved.getAccountName());
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η μέθοδος update τροποποιεί 
     * επιτυχώς τα δεδομένα ενός υπάρχοντος λογαριασμού (π.χ. το υπόλοιπο).
     */
    @Test
    public void updateAccountBalance() {
        Account account = new Account("Savings");
        int id = (int) accountDao.insert(account);
        
        account.set(500.0f);
        account.setAccountId(id);
        accountDao.update(account);
        
        Account updated = accountDao.getAccountById(id);
        assertEquals(500.0f, updated.getBalance(), 0.001);
    }
}