package com.example.familybudgetapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;

import com.example.familybudgetapp.Database.HashUtil;

import org.junit.Test;

/**
 * Κλάση αυτόματων ελέγχων για την κλάση HashUtil.
 * Επαληθεύει την ορθή λειτουργία της κρυπτογράφησης των κωδικών πρόσβασης.
 */
public class HashUtilTest {

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι ο ίδιος κωδικός πρόσβασης παράγει 
     * πάντα το ίδιο hash (deterministic behavior).
     */
    @Test
    public void testHashConsistency() {
        String password = "password123";
        String hash1 = HashUtil.hashPassword(password);
        String hash2 = HashUtil.hashPassword(password);
        
        assertNotNull(hash1);
        assertEquals(hash1, hash2);
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι διαφορετικοί κωδικοί πρόσβασης 
     * παράγουν διαφορετικά hashes (αποφυγή συγκρούσεων).
     */
    @Test
    public void testDifferentPasswordsProduceDifferentHashes() {
        String hash1 = HashUtil.hashPassword("password123");
        String hash2 = HashUtil.hashPassword("123password");
        
        assertNotEquals(hash1, hash2);
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το παραγόμενο hash έχει το 
     * αναμενόμενο μήκος για τον αλγόριθμο SHA-256 (64 χαρακτήρες σε hex).
     */
    @Test
    public void testHashLength() {
        String hash = HashUtil.hashPassword("anyPassword");
        assertEquals(64, hash.length());
    }
}