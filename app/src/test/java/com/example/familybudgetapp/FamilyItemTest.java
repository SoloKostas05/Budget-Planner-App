package com.example.familybudgetapp;

import static org.junit.Assert.assertEquals;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Test;
import org.junit.runner.RunWith;
import java.util.ArrayList;
import java.util.List;

/**
 * Κλάση αυτόματων ελέγχων για τον FamilyItem Adapter.
 * Ελέγχει την ορθή διαχείριση της λίστας αιτημάτων συμμετοχής σε οικογένεια.
 */
@RunWith(AndroidJUnit4.class)
public class FamilyItemTest {

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι ο Adapter επιστρέφει τον σωστό αριθμό 
     * στοιχείων (item count) βάσει της λίστας δεδομένων που του παρέχεται.
     */
    @Test
    public void testGetItemCount() {
        List<Invite> testInvites = new ArrayList<>();
        testInvites.add(new Invite());
        testInvites.add(new Invite());
        
        FamilyItem adapter = new FamilyItem(testInvites);
        
        assertEquals(2, adapter.getItemCount());
    }
}