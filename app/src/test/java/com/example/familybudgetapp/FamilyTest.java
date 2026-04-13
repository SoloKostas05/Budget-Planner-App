package com.example.familybudgetapp;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;

/**
 * Κλάση αυτόματων ελέγχων για τη λογική της οικογένειας (Family).
 * Περιλαμβάνει ελέγχους για τη διαχείριση μελών και ποσοστών συμμετοχής.
 */
public class FamilyTest {

    private Family family;
    private Member protector;

    @Before
    public void setUp() {
        protector = new Member(0,"Admin", "User");
        // Initialize protector's accounts for commit tests
        protector.getPersonalAccount().setBalance(1000.0f);

        family = new Family(protector, "Test Family");
        // Initialize Family Accounts to avoid NullPointerException during commit
        family.FamilyAccount = new FamilyAccount("Family Account");
        family.setFamilySavingsAccount(new FamilyAccount("Family Savings"));
        family.setFamilyHistory(new ArrayList<>());
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι κατά τη δημιουργία οικογένειας, 
     * ο δημιουργός ορίζεται ως προστάτης και προστίθεται στη λίστα μελών.
     */
    @Test
    public void testFamilyCreation() {
        assertEquals("Test Family", family.getFamilyName());
        assertTrue(family.getFamilyMembers().contains(protector));
        assertEquals(1, family.getFamilyMembers().size());
    }

    /**
     * Σκοπός: Ο έλεγχος διαπιστώνει αν η προσθήκη νέου μέλους γίνεται σωστά 
     * και αν αποδίδεται το προκαθορισμένο ποσοστό συμμετοχής (5%).
     */
    @Test
    public void testAddMember() {
        Member newMember = new Member(0,"John", "Doe");
        family.addMember(newMember);
        
        assertEquals(2, family.getFamilyMembers().size());
        assertEquals(Integer.valueOf(5), family.commitPercentage.get(1));
    }

    /**
     * Checks if addMember prevents duplicate members.
     */
    @Test
    public void testAddDuplicateMember() {
        family.addMember(protector); // Try to add protector again
        assertEquals(1, family.getFamilyMembers().size());
    }

    @Test
    public void testSetProtector() {
        Member newProtector = new Member(2, "Jane", "Doe");
        family.setProtector(newProtector);
        assertEquals(newProtector, family.getProtector());
    }

    @Test
    public void testSetFamilyName() {
        family.setFamilyName("New Name");
        assertEquals("New Name", family.getFamilyName());
    }

    /**
     * Verifies the financial transfer logic of commit().
     * Logic: Protector has 1000 -> 10% commit -> 100 withdrawn.
     * Family Account starts at 0 -> 100 deposited.
     */
    @Test
    public void testCommitLogic() {
        // 1. Setup Protector Funds (done in setUp: 1000.0f)
        // Protector commit is 10% by default.

        // 2. Setup a Second Member
        Member member2 = new Member(2, "Member2", "email");
        member2.getPersonalAccount().setBalance(500.0f); // 500 balance
        family.addMember(member2);
        // Member2 commit is 5% by default (5% of 500 = 25.0f).

        // 3. Execute Commit
        family.commit();

        // 4. Validate Protector Balances
        // 1000 - 100 = 900
        assertEquals(900.0f, protector.getPersonalAccount().getBalance(), 0.001);

        // 5. Validate Member2 Balances
        // 500 - 25 = 475
        assertEquals(475.0f, member2.getPersonalAccount().getBalance(), 0.001);

        // 6. Validate Family Account Balance
        // 0 + 100 (from protector) + 25 (from member2) = 125
        assertEquals(125.0f, family.FamilyAccount.getBalance(), 0.001);
    }
}