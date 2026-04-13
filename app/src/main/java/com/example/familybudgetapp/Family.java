package com.example.familybudgetapp;

import android.content.Context;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.example.familybudgetapp.Database.AppDatabase;

import java.util.ArrayList ;
import java.util.List ;
import java.util.Scanner ;

/**
 * Η κλάση Family αναπαριστά μια οικογένεια στο σύστημα και διαχειρίζεται
 * τα μέλη, τους κοινούς λογαριασμούς και τις συλλογικές συναλλαγές.
 * Υποστηρίζει τηRoom database μέσω της οντότητας "families". [cite: 72]
 */
@Entity(tableName = "families")
public class Family {
    @PrimaryKey(autoGenerate = true)
    public int familyId ;
    public String familyName ;
    public int familySavingsId ;
    public int familyAccountId ;
    public int protectorId;
    public  List<Integer> commitPercentage ;


    @Ignore
    public String currentDate = "9/12/2025" ;
    @Ignore
    public  List<Member> members ;
    @Ignore
    public Member protector ;
    @Ignore
    private FamilyAccount familySavingsAccount ;
    @Ignore
    private List<Transaction> familyHistory;
    @Ignore
    public FamilyAccount FamilyAccount ;

    //-----------------Constractors----------------------

    public Family(){

    }

    public Family(Member protector,String name){
        this.familyName = name ;
        this.protector = protector ;
        this.members = new ArrayList<Member>();
        this.members.add(protector) ;
        this.commitPercentage = new ArrayList<Integer>();
        this.commitPercentage.add(10) ; // this is the default percentage for the protector to commit it can always be changed later

    }

    // ------------- Manage Family Members --------------------
    /**
     * Προσθέτει ένα νέο μέλος στην οικογένεια και ορίζει το προεπιλεγμένο
     * ποσοστό συμμετοχής στις κοινές δαπάνες. [cite: 72]
     * @param newMember Το αντικείμενο του μέλους προς προσθήκη.
     */
    public void addMember (Member newMember){
        if(newMember != null && members != null) {
            if (members.contains(newMember)){
                return;
            }
            members.add(newMember);
            this.commitPercentage.add(5); // this is the default percentage for every new member to commit it can always be changed later
        }
    }

    public void leave(Member m, Context context){
        AppDatabase db = AppDatabase.getInstance(context);

        if (m.isProtector && members.size() >= 2 ) {
            members.remove(0);
            commitPercentage.remove(0);

            Member newProtector = members.get(0);
            newProtector.isProtector = true;

            this.protectorId = newProtector.getMemberId();

            db.memberDao().update(newProtector);

            m.isProtector = false;
            m.currentFamily = null;
            m.familyId = 0;
            db.memberDao().update(m);

            db.familyDao().update(this);
        }else if (m.isProtector && members.size() == 1){
            db.familyDao().delete(this);
            m.isProtector = false;
            m.currentFamily = null;
            m.familyId = 0;
            db.memberDao().update(m);
        }else {
            members.remove(m);
            commitPercentage.remove(members.indexOf(m));
            m.currentFamily = null;
            db.memberDao().update(m);
            db.familyDao().update(this);
        }
    }

    public void setProtector(Member newProtector){
        this.protector = newProtector ;

    }


    // --------------- manage family money accounts -----------------

    /**
     * Εκτελεί τη διαδικασία μεταφοράς χρημάτων από τους προσωπικούς
     * λογαριασμούς των μελών στον οικογενειακό λογαριασμό. [cite: 72]
     */
    public void commit(){
        int i = 0 ;
        for (Member m : members){
            float amount = (float) (m.getPersonalAccount().getBalance() * commitPercentage.get(i) / 100);
            m.newTransaction(amount , currentDate , "commit to family" , "Personal Account","Withdraw");
            System.out.println("The amount of " + amount + " was deposited in the Family account ");
            this.protector.newFamilyTransaction(amount , currentDate, " commit to family " , "Family Account" , "Deposit") ;
            System.out.println("The amount of " + amount + " was deposited in the Family account ");
            i++ ;
        }
    }

    public void adjustParticipationRate(int x, int value, Context context){
        Member cm = members.get(x) ;
        if ( cm != null ){
            commitPercentage.set(x,value) ;
            DataRepository.getUser().getFamily().commitPercentage.set(x,value);
            // Remove focus and hide keyboard after pressing enter
            AppDatabase db = AppDatabase.getInstance(context);
            db.familyDao().update(DataRepository.getUser().getFamily());
            System.out.println("The commit percentage has been updated ");

        }
    }

    // Getters
    public List<Transaction> getFamilyHistory() {
        return familyHistory;
    }
    public FamilyAccount getFamilySavingsAccount(){
        return familySavingsAccount;
    }
    public void printFamilyBalance(){
        System.out.println("The family account has a balance of : " + FamilyAccount.getBalance() );
        System.out.println("The family savings account has a balance of : " + familySavingsAccount.getBalance()) ;
    }
    public List<Member> getFamilyMembers(){
        return this.members ;
    }
    public int getFamilyId(){
        return familyId;
    }
    public Member getProtector(){
        return this.protector ;
    }
    public String getFamilyName(){
        return this.familyName ;
    }

    // Prints
    public void printMembers(){
        int i = 0 ;
        for (Member m : this.members){
            System.out.println("Member : " + m.getName() + " Position : " + i + " in the family " + " with participation rate : " + commitPercentage.get(i) );
            i ++ ;
        }


    }

    public void setFamilySavingsAccount(FamilyAccount familyAccount) {
        this.familySavingsAccount = familyAccount;
    }
    public void setFamilyHistory(List<Transaction> familyHistory1) {
        this.familyHistory = familyHistory1;
    }

    public void setFamilyName(String testFamily) {
        this.familyName = testFamily;
    }
}