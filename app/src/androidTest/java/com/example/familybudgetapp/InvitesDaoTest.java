package com.example.familybudgetapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import android.content.Context;
import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.familybudgetapp.Database.AppDatabase;
import com.example.familybudgetapp.Database.InvitesDao;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import java.util.List;

/**
 * Κλάση αυτόματων ελέγχων για τον InvitesDao.
 * Επαληθεύει τις λειτουργίες εισαγωγής, ανάκτησης και διαγραφής προσκλήσεων.
 */
@RunWith(AndroidJUnit4.class)
public class InvitesDaoTest {

    private AppDatabase db;
    private InvitesDao invitesDao;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class).build();
        invitesDao = db.invitesDao();
    }

    @After
    public void closeDb() {
        db.close();
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι μια πρόσκληση αποθηκεύεται σωστά στη βάση
     * και μπορεί να ανακτηθεί χρησιμοποιώντας το ID του μέλους.
     */
    @Test
    public void testInsertAndGetInvites() {
        Invite invite = new Invite();
        invite.setMemberId(5);
        invitesDao.insert(invite);

        List<Invite> results = invitesDao.getInvitesByMemberId(5);
        assertNotNull(results);
        assertEquals(1, results.size());
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η διαγραφή μιας πρόσκλησης λειτουργεί ορθά
     * και η εγγραφή αφαιρείται από τον πίνακα invites.
     */
    @Test
    public void testDeleteInvite() {
        Invite invite = new Invite();
        invite.setMemberId(10);
        int id = (int) invitesDao.insert(invite);
        invite.setInviteId(id);

        invitesDao.delete(invite);
        List<Invite> results = invitesDao.getInvitesByMemberId(10);
        assertTrue(results.isEmpty());
    }
}