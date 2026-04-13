package com.example.familybudgetapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import android.content.Context;
import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.familybudgetapp.Database.AppDatabase;
import com.example.familybudgetapp.Database.MemberDao;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import java.util.List;

/**
 * Κλάση αυτόματων ελέγχων για τον MemberDao.
 * Επαληθεύει την ορθή εκτέλεση των ερωτημάτων SQL για τα μέλη της οικογένειας στη Room DB.
 */
@RunWith(AndroidJUnit4.class)
public class MemberDaoTest {

    private AppDatabase db;
    private MemberDao memberDao;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class).build();
        memberDao = db.memberDao();
    }

    @After
    public void closeDb() {
        db.close();
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι ένα μέλος εισάγεται σωστά στη βάση 
     * και μπορεί να ανακτηθεί βάσει του μοναδικού αναγνωριστικού του (ID).
     */
    @Test
    public void testInsertAndGetMember() {
        Member member = new Member(1, "Giannis", "giannis@mail.com");
        long id = memberDao.insert(member);
        
        Member retrieved = memberDao.getMemberById((int) id);
        assertNotNull(retrieved);
        assertEquals("Giannis", retrieved.getName());
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η μέθοδος getFamilyMembersById επιστρέφει 
     * όλα τα μέλη που ανήκουν στο ίδιο familyId.
     */
    @Test
    public void testGetFamilyMembers() {
        Member m1 = new Member(1, "Papa", "papa@mail.com");
        m1.familyId = 10;
        Member m2 = new Member(2, "Mama", "mama@mail.com");
        m2.familyId = 10;
        
        memberDao.insert(m1);
        memberDao.insert(m2);
        
        List<Member> family = memberDao.getFamilyMembersById(10);
        assertEquals(2, family.size());
    }
}