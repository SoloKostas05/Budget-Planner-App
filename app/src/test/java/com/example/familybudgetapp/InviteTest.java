package com.example.familybudgetapp;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Κλάση αυτόματων ελέγχων για την οντότητα Invite.
 * Ελέγχει την ορθή δημιουργία και ανάκτηση στοιχείων πρόσκλησης.
 */
public class InviteTest {

    private Invite invite;
    private Member testReceiver;
    private Family testSender;

    @Before
    public void setUp() {
        testReceiver = new Member(0,"George", "Papadopoulos");
        testReceiver.setMemberId(101);
        testSender = new Family(new Member(0,"Admin", "User"), "Papadopoulos Family");
        testSender.familyId = 50;
        
        invite = new Invite(testSender, testReceiver);
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι κατά την κατασκευή μιας πρόσκλησης, 
     * το ID του παραλήπτη αποθηκεύεται σωστά στο πεδίο memberId.
     */
    @Test
    public void testInviteConstructorSetsMemberId() {
        assertEquals(101, invite.getMemberId());
    }

    /**
     * Σκοπός: Ο έλεγχος διαπιστώνει αν οι μέθοδοι πρόσβασης (getters) επιστρέφουν 
     * τα σωστά αντικείμενα αποστολέα και παραλήπτη που ορίστηκαν στον constructor.
     */
    @Test
    public void testGetSenderAndReceiver() {
        assertEquals(testSender, invite.getSender());
        assertEquals(testReceiver, invite.getReceiver());
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η χειροκίνητη ανάθεση ID οικογένειας 
     * (familyId) λειτουργεί σωστά για τις ανάγκες της βάσης δεδομένων.
     */
    @Test
    public void testSetAndGetFamilyId() {
        invite.setFamilyId(50);
        assertEquals(50, invite.getFamilyId());
    }
}