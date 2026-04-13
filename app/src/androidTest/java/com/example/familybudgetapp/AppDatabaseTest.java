package com.example.familybudgetapp;

import static org.junit.Assert.assertNotNull;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import com.example.familybudgetapp.Database.AppDatabase;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Κλάση αυτόματων ελέγχων για τη βάση δεδομένων AppDatabase.
 * Ελέγχει την ορθή αρχικοποίηση του Singleton instance και την πρόσβαση στα DAOs.
 */
@RunWith(AndroidJUnit4.class)
public class AppDatabaseTest {

    private AppDatabase db;

    @Before
    public void createDb() {
        // Χρήση του ApplicationContext για την αρχικοποίηση της βάσης
        db = AppDatabase.getInstance(ApplicationProvider.getApplicationContext());
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι η μέθοδος getInstance επιστρέφει 
     * ένα έγκυρο αντικείμενο βάσης δεδομένων (Singleton) που δεν είναι null.
     */
    @Test
    public void testDatabaseInstanceNotNull() {
        assertNotNull(db);
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η βάση παρέχει πρόσβαση στα απαραίτητα 
     * αντικείμενα DAO (π.χ. UserDao) για την εκτέλεση ερωτημάτων.
     */
    @Test
    public void testDaoAccess() {
        assertNotNull(db.userDao());
        assertNotNull(db.memberDao());
    }
}