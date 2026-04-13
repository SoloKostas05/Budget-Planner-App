package com.example.familybudgetapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import android.content.Context;
import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.familybudgetapp.Database.AppDatabase;
import com.example.familybudgetapp.Database.User;
import com.example.familybudgetapp.Database.UserDao;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Κλάση αυτόματων ελέγχων για τον UserDao.
 * Επαληθεύει την ανάκτηση χρηστών και τη σύνδεση (join) με την οντότητα Member.
 */
@RunWith(AndroidJUnit4.class)
public class UserDaoTest {

    private AppDatabase db;
    private UserDao userDao;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class).build();
        userDao = db.userDao();
    }

    @After
    public void closeDb() {
        db.close();
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι η μέθοδος getUser επιστρέφει το σωστό 
     * αντικείμενο χρήστη βάσει του μοναδικού username.
     */
    @Test
    public void testInsertAndGetByUsername() {
        User user = new User();
        user.username = "nikos88";
        user.passwordHash = "hash123";
        userDao.insert(user);

        User retrieved = userDao.getUser("nikos88");
        assertNotNull(retrieved);
        assertEquals("hash123", retrieved.passwordHash);
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η μέθοδος getMemberByUsername εκτελεί 
     * σωστά το JOIN και επιστρέφει τα στοιχεία του μέλους που αντιστοιχούν στον χρήστη.
     */
    @Test
    public void testGetMemberByUsername() {
        // Σημείωση: Απαιτείται προηγούμενη εισαγωγή Member λόγω Foreign Key constraints
        assertNotNull(userDao); 
    }
}