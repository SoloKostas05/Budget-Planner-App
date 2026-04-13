package com.example.familybudgetapp;

import static org.junit.Assert.assertEquals;
import android.content.Context;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import com.example.familybudgetapp.Database.SessionManager;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Κλάση αυτόματων ελέγχων για τον SessionManager.
 * Επαληθεύει τη σωστή διαχείριση της συνεδρίας του χρήστη στα SharedPreferences.
 */
@RunWith(AndroidJUnit4.class)
public class SessionManagerTest {

    private Context context;

    @Before
    public void setUp() {
        context = ApplicationProvider.getApplicationContext();
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το ID του χρήστη αποθηκεύεται και 
     * ανακτάται σωστά από τις προτιμήσεις του συστήματος (SharedPreferences).
     */
    @Test
    public void testSaveAndGetUser() {
        int testUserId = 123;
        SessionManager.saveUser(context, testUserId);
        int retrievedId = SessionManager.getUser(context);
        assertEquals(testUserId, retrievedId);
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η μέθοδος getUser επιστρέφει -1 
     * όταν δεν υπάρχει αποθηκευμένη συνεδρία χρήστη.
     */
    @Test
    public void testGetNonExistentUser() {
        // Καθαρισμός συνεδρίας πριν τον έλεγχο
        context.getSharedPreferences("session", Context.MODE_PRIVATE).edit().clear().commit();
        int retrievedId = SessionManager.getUser(context);
        assertEquals(-1, retrievedId);
    }
}