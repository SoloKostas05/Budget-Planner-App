package com.example.familybudgetapp;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;

/**
 * Κλάση αυτόματων ελέγχων για τον MemberItem Adapter.
 * Ελέγχει την ορθή διαχείριση της λίστας μελών και των ποσοστών συμμετοχής.
 */
public class MemberItemTest {

    private MemberItem adapter;
    private List<Member> members;
    private List<Integer> percentages;

    @Before
    public void setUp() {
        members = new ArrayList<>();
        members.add(new Member(1, "Nikos", "nikos@mail.com"));
        members.add(new Member(2, "Maria", "maria@mail.com"));

        percentages = new ArrayList<>();
        percentages.add(10);
        percentages.add(5);

        adapter = new MemberItem(members, percentages);
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι ο Adapter επιστρέφει τον σωστό αριθμό 
     * στοιχείων (item count) βάσει της λίστας μελών που του δίνεται.
     */
    @Test
    public void testGetItemCount() {
        assertEquals(2, adapter.getItemCount());
    }
}