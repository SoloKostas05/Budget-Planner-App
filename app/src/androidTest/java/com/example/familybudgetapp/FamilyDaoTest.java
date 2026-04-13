package com.example.familybudgetapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import android.content.Context;
import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import com.example.familybudgetapp.Database.AppDatabase;
import com.example.familybudgetapp.Database.FamilyDao;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Κλάση αυτόματων ελέγχων για τον FamilyDao.
 * Ελέγχει την ορθή εκτέλεση των λειτουργιών CRUD στον πίνακα families.
 */
@RunWith(AndroidJUnit4.class)
public class FamilyDaoTest {

    private AppDatabase db;
    private FamilyDao familyDao;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class).build();
        familyDao = db.familyDao();
    }

    @After
    public void closeDb() {
        db.close();
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι μια οικογένεια εισάγεται σωστά 
     * και μπορεί να ανακτηθεί βάσει του μοναδικού της ID.
     */
    @Test
    public void testInsertAndGetFamily() {
        Family family = new Family();
        family.familyName = "Smith Family";
        int id = (int) familyDao.insert(family);
        
        Family retrieved = familyDao.getFamilyById(id);
        assertEquals("Smith Family", retrieved.getFamilyName());
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η διαγραφή μιας οικογένειας 
     * απομακρύνει οριστικά την εγγραφή από τη βάση δεδομένων.
     */
    @Test
    public void testDeleteFamily() {
        Family family = new Family();
        family.familyName = "To Delete";
        int id = (int) familyDao.insert(family);
        family.familyId = id;
        
        familyDao.delete(family);
        assertNull(familyDao.getFamilyById(id));
    }
}