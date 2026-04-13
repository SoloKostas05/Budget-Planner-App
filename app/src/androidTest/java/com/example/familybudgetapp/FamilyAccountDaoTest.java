package com.example.familybudgetapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import android.content.Context;
import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.familybudgetapp.Database.AppDatabase;
import com.example.familybudgetapp.Database.FamilyAccountDao;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Κλάση αυτόματων ελέγχων για τον FamilyAccountDao.
 * Επαληθεύει την ορθή αλληλεπίδραση με τον πίνακα FamilyAccount στη Room DB.
 */
@RunWith(AndroidJUnit4.class)
public class FamilyAccountDaoTest {

    private AppDatabase db;
    private FamilyAccountDao familyAccountDao;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class).build();
        familyAccountDao = db.familyAccountDao();
    }

    @After
    public void closeDb() {
        db.close();
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι ένας οικογενειακός λογαριασμός εισάγεται 
     * σωστά στη βάση και ανακτάται αυτούσιος βάσει του ID του.
     */
    @Test
    public void testInsertAndGetFamilyAccount() {
        FamilyAccount account = new FamilyAccount("Family Savings");
        account.setBalance(1500.0f);
        long id = familyAccountDao.insert(account);
        
        FamilyAccount retrieved = familyAccountDao.getFamilyAccountById((int) id);
        assertNotNull(retrieved);
        assertEquals("Family Savings", retrieved.getType());
        assertEquals(1500.0f, retrieved.getBalance(), 0.001);
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η μέθοδος update ενημερώνει σωστά 
     * το υπόλοιπο του οικογενειακού λογαριασμού στη βάση δεδομένων.
     */
    @Test
    public void testUpdateFamilyAccount() {
        FamilyAccount account = new FamilyAccount("Family Checking");
        int id = (int) familyAccountDao.insert(account);
        
        account.setFamilyAccountId(id);
        account.setBalance(2000.0f);
        familyAccountDao.update(account);
        
        FamilyAccount updated = familyAccountDao.getFamilyAccountById(id);
        assertEquals(2000.0f, updated.getBalance(), 0.001);
    }
}