package com.example.familybudgetapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import com.example.familybudgetapp.Database.Converters;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Κλάση αυτόματων ελέγχων για την κλάση Converters.
 * Επαληθεύει τη σωστή μετατροπή λιστών σε String και το αντίστροφο για τη Room DB.
 */
public class ConvertersTest {

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι μια λίστα ακεραίων μετατρέπεται 
     * σωστά σε μια συμβολοσειρά με διαχωριστικά κόμματα.
     */
    @Test
    public void testFromIntegerList() {
        List<Integer> list = Arrays.asList(10, 20, 30);
        String result = Converters.fromIntegerList(list);
        assertEquals("10,20,30,", result);
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η μέθοδος επιστρέφει null 
     * όταν η εισερχόμενη λίστα είναι κενή (null).
     */
    @Test
    public void testFromIntegerListNull() {
        assertNull(Converters.fromIntegerList(null));
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι μια συμβολοσειρά με κόμματα 
     * μετατρέπεται σωστά πίσω στην αρχική λίστα ακεραίων (List<Integer>).
     */
    @Test
    public void testToIntegerList() {
        String data = "5,15,25";
        List<Integer> result = Converters.toIntegerList(data);
        assertEquals(3, result.size());
        assertEquals(Integer.valueOf(15), result.get(1));
    }

    /**
     * Σκοπός: Ο έλεγχος διαπιστώνει ότι η μετατροπή μιας κενής συμβολοσειράς 
     * επιστρέφει μια αρχικοποιημένη αλλά κενή λίστα.
     */
    @Test
    public void testToIntegerListEmpty() {
        List<Integer> result = Converters.toIntegerList("");
        assertTrue(result.isEmpty());
    }
}