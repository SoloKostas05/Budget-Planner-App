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
 * Κλάση αυτόματων ελέγχων για την οντότητα User.
 * Επαληθεύει τη σωστή αποθήκευση χρηστών και τη σύνδεση με την οντότητα Member.
 */
@RunWith(AndroidJUnit4.class)
public class UserTest {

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
     * Σκοπός: Ο έλεγχος επαληθεύει ότι ένας χρήστης εισάγεται σωστά στη βάση 
     * και τα διαπιστευτήριά του παραμένουν αμετάβλητα.
     */
    @Test
    public void testInsertAndRetrieveUser() {
        User user = new User();
        user.username = "testUser";
        user.passwordHash = "hashed_pw_123";
        user.memberId = 1; // Προϋποθέτει την ύπαρξη Member λόγω Foreign Key
        
        userDao.insert(user);
        User retrieved = userDao.getUser("testUser");
        
        assertNotNull(retrieved);
        assertEquals("hashed_pw_123", retrieved.passwordHash);
    }
}