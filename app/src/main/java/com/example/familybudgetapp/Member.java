package com.example.familybudgetapp ;
import android.content.Context;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.example.familybudgetapp.Database.AppDatabase;

import java.util.ArrayList ;
import java.util.List ;
/**
 * Η κλάση Member αναπαριστά έναν χρήστη της εφαρμογής.
 * Διαχειρίζεται τους προσωπικούς λογαριασμούς, το ιστορικό συναλλαγών
 * και τις αλληλεπιδράσεις με την οικογένεια (δημιουργία, προσκλήσεις, μεταφορές).
 */
@Entity
public class Member {
    @PrimaryKey(autoGenerate = true)
    public int memberId;
    public String name;
    public String email;
    public int familyId;
    public int savingsId;
    public int personalId;
    public int pendingInvitesId;
    public boolean isProtector;
    @Ignore
    public List<Transaction> personalHistory;
    @Ignore
    public List<Transaction> savingsHistory;
    @Ignore
    public List<Invite> pendingInvites;
    @Ignore
    public Account savingsAccount;
    @Ignore
    public Account personalAccount;
    @Ignore
    public Family currentFamily;

    public Member() {//i add this constractor
        this.savingsAccount = new Account("Personal Savings");
        this.personalAccount = new Account("Personal Account");

        this.personalHistory = new ArrayList<>();
        this.savingsHistory = new ArrayList<>();

        this.pendingInvites = new ArrayList<>();

        this.currentFamily = null ;
        this.isProtector=false;
    }

    public Member(int memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;

        this.savingsAccount = new Account("Personal Savings");
        this.personalAccount = new Account("Personal Account");

        this.personalHistory = new ArrayList<>();
        this.savingsHistory = new ArrayList<>();

        this.pendingInvites = new ArrayList<>();

        this.currentFamily = null ;
        this.isProtector=false;
    }

    //----------------- transactions ---------------------------
    /**
     * Πραγματοποιεί μια νέα συναλλαγή σε έναν από τους προσωπικούς λογαριασμούς.
     * @param amount Το ποσό της συναλλαγής.
     * @param date Η ημερομηνία της συναλλαγής.
     * @param reason Η αιτιολογία της κίνησης.
     * @param accountType Ο τύπος λογαριασμού (π.χ. "Personal Account").
     * @param transactionType Ο τύπος κίνησης (π.χ. "Deposit", "Withdraw").
     */
    public void newTransaction(float amount, String date, String reason, String accountType, String transactionType) {
        Account selectedAccount = null;
        Transaction t = new Transaction(amount, date, reason, accountType, transactionType,memberId);

        if (accountType.equals("Personal Savings")) {
            selectedAccount = this.savingsAccount;
        } else if (accountType.equals("Personal Account")) {
            selectedAccount = this.personalAccount;
        } else {
            System.out.println("Invalid Account Type ");
            return;
        }

        if (transactionType.equals("Deposit")) {
            selectedAccount.deposit(amount);
            this.personalHistory.add(t);
        } else if (transactionType.equals("Withdraw")) {
            selectedAccount.withdraw(amount);
            this.personalHistory.add(t);
        } else if (transactionType.equals("Transfer")) {
            transfer(amount, accountType, date, reason);
        } else {
            System.out.println("Invalid Transaction type");
        }


    }
    public void transfer(float amount, String sender, String date, String reason) {
        Account senderAcc;
        Account receiverAcc;
        if (sender.equals("Personal Account")) {
            senderAcc = this.personalAccount;
            receiverAcc = this.savingsAccount;
        } else if (sender.equals("Personal Savings")) {
            senderAcc = this.savingsAccount;
            receiverAcc = this.personalAccount;
        } else {
            return;
        }


        if (senderAcc.getBalance() >= amount) {
            senderAcc.withdraw(amount);
            receiverAcc.deposit(amount);

        } else {
            System.out.println("Inefficient Funds");
            return;
        }

        Transaction senderTransaction = new Transaction(amount, date, reason, senderAcc.getAccountName(), "Withdraw",memberId);
        Transaction receiverTransaction = new Transaction(amount, date, reason, receiverAcc.getAccountName(), "Deposit",memberId);
        if(sender.equals("Personal Account")){
            this.personalHistory.add(senderTransaction);
            this.savingsHistory.add(receiverTransaction);
        }else{
            this.personalHistory.add(receiverTransaction) ;
            this.savingsHistory.add(senderTransaction );
        }
    }


    // ---------------------- Invites -------------------------

    public void acceptInvite(Invite currentInvite,Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        if (this.currentFamily == null && currentInvite.getFamily() != null && currentInvite.getReceiver() != null) {
            this.currentFamily = currentInvite.getSender();
            familyId = currentInvite.getSender().familyId;
            currentFamily.addMember(currentInvite.getReceiver());
            pendingInvites.remove(currentInvite);
            db.invitesDao().delete(currentInvite);
            db.memberDao().update(this);
            db.familyDao().update(currentInvite.getFamily());
            System.out.println("You have succesfully joined the famly");
        } else {
            System.out.println("You are already a family member you cannot join a new family before leaving your current one");
        }
    }
    public void rejectInvite(Family family, Context context) {
        boolean found = false;
        Invite currentInvite = null;
        for (Invite i : pendingInvites) {
            if (i.getFamily() == family) {
                currentInvite = i;
                found = true;
            }
        }
        if (!found) {
            System.out.println("The invite was not found");
            return;
        }
        AppDatabase db = AppDatabase.getInstance(context);
        db.invitesDao().delete(pendingInvites.get(pendingInvites.indexOf(currentInvite)));
        db.memberDao().update(this);
        pendingInvites.remove(currentInvite);

        // remove the invite from the invite list
    }
    public void receiveInvite(Invite i) {
        System.out.println("The user with name: " + i.getReceiver().getMemberId() + " has received an invite from the family "
                + i.getFamily().getFamilyId());
        this.pendingInvites.add(i);
    }

    // --------------------- Family ------------------------

    public Family createFamily(String name) {
        if (currentFamily == null) {
            this.isProtector = true;

            Family newFamily = new Family(this, name);
            newFamily.FamilyAccount = new FamilyAccount("Family Account");
            newFamily.setFamilySavingsAccount(new FamilyAccount("Family Savings"));
            newFamily.setFamilyHistory(new ArrayList<>());
            currentFamily = newFamily;
            return newFamily;
        } else {
            System.out.println("You cannot create a family while you are already in one");
        }
        return null;
    }
    public void leaveFamily(Context context) {
        if (this.currentFamily == null) {
            System.out.println("You cannot leave a family when you are not already a member in one");
        } else {
            currentFamily.leave(this, context); // in case we have a protector leaving the team we shoud find his replacment
        }
    }

    // ----------------Setters -----------------------

    public void setSavings(float x) {
        savingsAccount.set(x);
    }
    public void setPersonal(float x) {
        personalAccount.set(x);
    }

    //----------------------------- Getters -----------------------------

    public int getMemberId() {
        return this.memberId;
    }
    public Family getFamily() {
        return this.currentFamily;
    }
    public String getName() {
        return this.name;
    }
    public String getEmail() {
        return this.email;
    }
    public Account getPersonalAccount() {
        return this.personalAccount;
    }
    public Account getSavingsAccount() {
        return this.savingsAccount;
    }
    public static String getMonth(String x) {
        // 1. Έλεγχος αν η ημερομηνία είναι κενή
        if (x == null || x.isEmpty()) {
            return "0"; // Επιστροφή 0 για να μη μετρηθεί
        }

        // 2. Χωρισμός με βάση το "/"
        String[] parts = x.split("/");

        // 3. Έλεγχος αν όντως χωρίστηκε σωστά σε τουλάχιστον 2 κομμάτια
        if (parts.length < 2) {
            return "0"; // Κάτι πήγε στραβά με τη μορφή της ημερομηνίας
        }

        String month = parts[1];
        return month.trim();
    }

    //-------------------------Protector-------------------------------
    /**
     * Πραγματοποιεί την αποστολή πρόσκλησης σε άλλον χρήστη.
     * @param context Το περιβάλλον της εφαρμογής για την εμφάνιση μηνυμάτων.
     * @param username Το όνομα χρήστη του παραλήπτη της πρόσκλησης.
     */
    public void sendInvite(Context context, String username){
        AppDatabase db = AppDatabase.getInstance(context);

        // This now returns the Member object instead of the User object
        Member receiver = db.userDao().getMemberByUsername(username);
        Invite i = new Invite(currentFamily, receiver);
        i.setMemberId(receiver.getMemberId());
        i.setFamilyId(currentFamily.getFamilyId());
        if(db.invitesDao().getInviteById(i.getInviteId(), receiver.getMemberId()) == null) db.invitesDao().insert(i);
        receiver.receiveInvite(i);

    }
    public void commitPercentage(){
        this.getFamily().commit() ;
    }
    public void newFamilyTransaction(float amount, String date, String reason, String accountType, String transactionType) {
        FamilyAccount selectedAccount = null;

        // Έλεγχος Λογαριασμού
        if (accountType.equals("Family Savings")) {
            selectedAccount = this.currentFamily.getFamilySavingsAccount();
        } else if (accountType.equals("Family Account")) {
            selectedAccount = this.currentFamily.FamilyAccount;
        } else {
            System.out.println("Invalid Account Type");
            return;
        }

        // --- ΔΙΟΡΘΩΣΗ 1: Προσθήκη των περιπτώσεων Transfer ---
        if (transactionType.equals("Deposit")) {
            selectedAccount.deposit(amount);
        } else if (transactionType.equals("Withdraw")) {
            selectedAccount.withdraw(amount);
        } else if (transactionType.equals("Transfer Sender")) {
            selectedAccount.withdraw(amount); // Ο αποστολέας χρεώνεται
        } else if (transactionType.equals("Transfer Receiver")) {
            selectedAccount.deposit(amount);  // Ο παραλήπτης πιστώνεται
        } else {
            System.out.println("Invalid Transaction Type: " + transactionType);
            return;
        }

        Transaction t = new Transaction(amount, date, reason, accountType, transactionType,memberId);
        DataRepository.getUser().currentFamily.getFamilyHistory().add(t);
        System.out.println("Transaction Completed");
    }
    public void familyTransfer(float x, String sender, String receiver, String date) {
        FamilyAccount senderAcc;
        FamilyAccount receiverAcc;

        if ((sender.equals("Family Savings") || sender.equals("Family Account")) &&
                (receiver.equals("Family Savings") || receiver.equals("Family Account"))) {

            if (sender.equals("Family Account")) { senderAcc = this.currentFamily.FamilyAccount; }
            else { senderAcc = this.currentFamily.getFamilySavingsAccount(); }

            if (receiver.equals("Family Account")) { receiverAcc = this.currentFamily.FamilyAccount; }
            else { receiverAcc = this.currentFamily.getFamilySavingsAccount(); }

            if (senderAcc.getBalance() >= x) {
                // Καταγραφή ως Transfer Sender για τον λογαριασμό που δίνει
                newFamilyTransaction(x, date, "Family Transfer", sender, "Transfer Sender");
                // Καταγραφή ως Transfer Receiver για τον λογαριασμό που παίρνει
                newFamilyTransaction(x, date, "Family Transfer", receiver, "Transfer Receiver");
            } else {
                // Εδώ μπορείς να προσθέσεις ένα Toast αν είσαι σε Activity context
                System.out.println("Insufficient funds");
            }
        }
    }

    public void setMemberId(int i) {
        this.memberId = i;
    }
}





