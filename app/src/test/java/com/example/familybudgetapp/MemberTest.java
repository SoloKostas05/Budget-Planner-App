package com.example.familybudgetapp;

import org.junit.Before;
import org.junit.Test;
import org.junit.Assert;

/**
 * Κλάση αυτόματων ελέγχων για την οντότητα Member.
 * Υλοποιείται σύμφωνα με τις προδιαγραφές της απαίτησης 4.3[cite: 71].
 */
public class MemberTest {

    private Member member;

    @Before
    public void setUp() {
        member = new Member(1, "John Doe", "john@example.com");
    }

    /**
     * Σκοπός: Επαλήθευση της ορθής αρχικοποίησης των πεδίων του μέλους
     * και της αυτόματης δημιουργίας των προσωπικών λογαριασμών.
     */
    @Test
    public void testMemberInitialization() {
        Assert.assertEquals(1, member.getMemberId());
        Assert.assertEquals("John Doe", member.getName());
        Assert.assertNotNull(member.personalAccount);
        Assert.assertNotNull(member.savingsAccount);
        Assert.assertEquals(0, member.personalHistory.size());
    }

    /**
     * Σκοπός: Έλεγχος της λειτουργίας κατάθεσης (Deposit) και της 
     * ορθής ενημέρωσης του ιστορικού συναλλαγών.
     */
    @Test
    public void testDepositTransaction() {
        member.newTransaction(100.0f, "09/12/2025", "Salary", "Personal Account", "Deposit");
        Assert.assertEquals(100.0f, member.getPersonalAccount().getBalance(), 0.001);
        Assert.assertEquals(1, member.personalHistory.size());
    }

    /**
     * Σκοπός: Έλεγχος της εσωτερικής μεταφοράς (Transfer) μεταξύ προσωπικού 
     * και αποταμιευτικού λογαριασμού και επαλήθευση των τελικών υπολοίπων.
     */
    @Test
    public void testInternalTransferSuccess() {
        member.getPersonalAccount().deposit(500.0f);
        // Χρήση της μεθόδου transfer όπως ορίζεται στην κλάση Member
        member.transfer(200.0f, "Personal Account", "09/12/2025", "To Savings");

        Assert.assertEquals(300.0f, member.getPersonalAccount().getBalance(), 0.001);
        Assert.assertEquals(200.0f, member.getSavingsAccount().getBalance(), 0.001);
    }

    /**
     * Σκοπός: Επαλήθευση ότι η δημιουργία οικογένειας αποτυγχάνει 
     * όταν το μέλος ανήκει ήδη σε κάποια άλλη οικογένεια.
     */
    @Test
    public void testCreateFamilyWhenAlreadyInOne() {
        member.createFamily("First Family");
        Family secondFamily = member.createFamily("Second Family");

        Assert.assertNull(secondFamily);
        Assert.assertEquals("First Family", member.getFamily().getFamilyName());
    }

    @Test
    public void testMemberGettersAndSetters() {
        member.setMemberId(5);
        Assert.assertEquals(5, member.getMemberId());
        Assert.assertEquals("john@example.com", member.getEmail());
    }

    @Test
    public void testGetMonthLogic() {
        // Valid date format check
        Assert.assertEquals("12", Member.getMonth("09/12/2025"));

        // Edge case: empty or null
        Assert.assertEquals("0", Member.getMonth(""));
        Assert.assertEquals("0", Member.getMonth(null));

        // Edge case: invalid format
        Assert.assertEquals("0", Member.getMonth("NoDate"));
    }

    @Test
    public void testSetPersonalAndSavingsBalance() {
        member.setPersonal(500.0f);
        Assert.assertEquals(500.0f, member.getPersonalAccount().getBalance(), 0.001);

        member.setSavings(1000.0f);
        Assert.assertEquals(1000.0f, member.getSavingsAccount().getBalance(), 0.001);
    }

    @Test
    public void testNewTransactionWithdrawInsufficient() {
        // Assuming Account allows negative balance or check is done in UI?
        // Checking Account.java: withdraw() ONLY checks "if (balance >= amount)".
        // So balance should NOT change if funds are insufficient.

        member.setPersonal(50.0f);
        member.newTransaction(100.0f, "date", "reason", "Personal Account", "Withdraw");

        // Balance should remain 50.0
        Assert.assertEquals(50.0f, member.getPersonalAccount().getBalance(), 0.001);
    }

    @Test
    public void testTransferInsufficientFunds() {
        member.setPersonal(100.0f);
        // Try to transfer 200 to savings
        member.transfer(200.0f, "Personal Account", "date", "reason");

        // Balances should remain unchanged
        Assert.assertEquals(100.0f, member.getPersonalAccount().getBalance(), 0.001);
        Assert.assertEquals(0.0f, member.getSavingsAccount().getBalance(), 0.001);
    }

    @Test
    public void testReceiveInvite() {
        Invite invite = new Invite();
        invite.setInviteId(99);
        Family sender = new Family(new Member(), "SenderFam");
        sender.familyId = 10;
        invite.setSender(sender);
        invite.setReceiver(member); // Ensure receiver is set for print log

        member.receiveInvite(invite);

        Assert.assertEquals(1, member.pendingInvites.size());
        Assert.assertEquals(10, member.pendingInvites.get(0).getSender().getFamilyId());
    }
}