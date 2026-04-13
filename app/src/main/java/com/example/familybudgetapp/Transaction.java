package com.example.familybudgetapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
/**
 * Η κλάση Transaction αναπαριστά μια οικονομική συναλλαγή στο σύστημα.
 * Αποτελεί οντότητα της βάσης δεδομένων (Room Entity) στον πίνακα "transactions"
 * και καταγράφει πληροφορίες όπως το ποσό, την ημερομηνία, τον τύπο λογαριασμού
 * και την αιτιολογία της κίνησης.
 */
@Entity(tableName = "transactions")
public class Transaction {
    @PrimaryKey(autoGenerate = true)
    private int transactionId ;
    private int memberId ;
    private float amount ;
    private String date ;
    private String reason ;
    private String accountType ;
    private String transactionType ;

    public Transaction(){

    }

    public Transaction(float amount,String date , String reason, String accountType , String transactionType,int memberId){
        this.amount = amount ;
        this.date = date ;
        this.reason = reason ;
        this.accountType = accountType ;
        this.transactionType = transactionType ;
        this.memberId = memberId ;
    }


    public String getAccountType(){
        return this.accountType ;
    }
    /**
     * Επιστρέφει μια περιγραφική αναπαράσταση της συναλλαγής σε μορφή κειμένου.
     * @return Μια συμβολοσειρά με τις λεπτομέρειες της συναλλαγής.
     */
    public String toString(){
        return (transactionType +":of " + amount + " at " + date +
                " to:  " + accountType + ", notes: " + reason
        );
    }

    public String getDate(){
        return this.date ;
    }

    public String getTransactionType(){
        return this.transactionType ;
    }
    public float getAmount(){
        return this.amount ;
    }
    /**
     * Ελέγχει αν η συναλλαγή μπορεί να πραγματοποιηθεί με βάση το διαθέσιμο υπόλοιπο.
     * @param x Το τρέχον υπόλοιπο του λογαριασμού προς έλεγχο.
     * @return true αν το υπόλοιπο επαρκεί ή αν η συναλλαγή δεν είναι ανάληψη, αλλιώς false.
     */
    public boolean checkComparedToBalance( float x){
        if ( this.amount > x && transactionType.equals("Withdraw" ) ){
            return false ;
        }
        return true ;
    }

    public void setAmount(float x){
        this.amount = x ;
    }
    public void setTransactionType(String x){
        this.transactionType = x ;
    }
    public void setAccountType(String x){
        this.accountType = x ;
    }
    public void setDate(String x){
        this.date = x ;
    }
    public void setReason(String x){
        this.reason = x ;
    }

    public String getReason(){
        return this.reason ;
    }


    public void setMemberId(int tmpMemberId) {
        this.memberId = tmpMemberId;
    }

    public int getMemberId() {
        return memberId;
    }
    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int tmpTransactionId) {
        this.transactionId = tmpTransactionId;
    }



}
