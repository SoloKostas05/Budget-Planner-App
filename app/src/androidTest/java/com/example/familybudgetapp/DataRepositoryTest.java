package com.example.familybudgetapp;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Κλάση αυτόματων ελέγχων για τον DataRepository.
 * Ελέγχει την ορθή διαχείριση της κατάστασης του συνδεδεμένου χρήστη στη μνήμη.
 */
public class DataRepositoryTest {

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι πριν από κάθε δοκιμή, ο στατικός χρήστης 
     * επανέρχεται σε null κατάσταση για να μην υπάρχουν παρεμβολές μεταξύ των tests.
     */
    @Before
    public void resetRepository() {
        DataRepository.setUser(null);
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι η μέθοδος setUser αποθηκεύει 
     * σωστά ένα αντικείμενο Member και η getUser το επιστρέφει αυτούσιο.
     */
    @Test
    public void testSetAndGetUser() {
        Member testMember = new Member(0,"John", "Doe");
        DataRepository.setUser(testMember);
        
        assertNotNull(DataRepository.getUser());
        assertEquals("John", DataRepository.getUser().getName());
    }

    /**
     * Σκοπός: Ο έλεγχος διαπιστώνει ότι η getUser επιστρέφει null 
     * όταν δεν έχει οριστεί κανένας χρήστης στο σύστημα.
     */
    @Test
    public void testGetUserReturnsNullInitially() {
        assertNull(DataRepository.getUser());
    }
}